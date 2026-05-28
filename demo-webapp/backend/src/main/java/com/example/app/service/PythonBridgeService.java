package com.example.app.service;

import com.example.app.common.BusinessException;
import com.example.app.config.PythonBridgeProperties;
import com.example.app.entity.dto.PythonCallRequest;
import com.example.app.entity.vo.PythonCallResult;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.annotation.PreDestroy;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class PythonBridgeService {
    private final PythonBridgeProperties properties;
    private final ObjectMapper objectMapper;
    private final AtomicLong requestId = new AtomicLong(1);
    private Process process;
    private BufferedWriter stdin;
    private BufferedReader stdout;
    private final StringBuilder stderrBuffer = new StringBuilder();

    public PythonBridgeService(PythonBridgeProperties properties, ObjectMapper objectMapper) {
        this.properties = properties;
        this.objectMapper = objectMapper;
    }

    public synchronized PythonCallResult call(PythonCallRequest request) {
        Path runner = Paths.get(properties.getBridgeRunner()).toAbsolutePath().normalize();
        Path scriptsDir = Paths.get(properties.getScriptsDir()).toAbsolutePath().normalize();
        if (!Files.isRegularFile(runner)) {
            throw new BusinessException("Python bridge runner not found: " + runner);
        }
        if (!Files.isDirectory(scriptsDir)) {
            throw new BusinessException("Python scripts directory not found: " + scriptsDir);
        }

        long startedAt = System.nanoTime();
        try {
            ensureProcess(runner, scriptsDir);
            long id = requestId.getAndIncrement();
            Map<String, Object> envelope = new LinkedHashMap<>();
            envelope.put("id", id);
            envelope.put("module", request.getModule());
            envelope.put("function", request.getFunction());
            envelope.put("payload", request.getPayload());

            stdin.write(objectMapper.writeValueAsString(envelope));
            stdin.newLine();
            stdin.flush();

            String line = readResponseLine();
            long durationMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startedAt);
            JsonNode root = objectMapper.readTree(line);
            long responseId = root.path("id").asLong(-1);
            if (responseId != id) {
                restartProcess();
                throw new BusinessException("Python bridge response id mismatch");
            }
            boolean success = root.path("success").asBoolean(false);
            Object data = root.has("data") ? objectMapper.convertValue(root.get("data"), Object.class) : null;
            String error = root.has("error") ? root.get("error").asText() : recentStderr();
            return new PythonCallResult(success, 0, data, line, error, durationMillis);
        } catch (IOException exception) {
            restartProcess();
            throw new BusinessException("Failed to execute Python bridge: " + exception.getMessage());
        }
    }

    @PreDestroy
    public synchronized void close() {
        restartProcess();
    }

    private void ensureProcess(Path runner, Path scriptsDir) throws IOException {
        if (process != null && process.isAlive()) {
            return;
        }
        restartProcess();
        ProcessBuilder processBuilder = new ProcessBuilder(Arrays.asList(
                properties.getExecutable(),
                runner.toString(),
                scriptsDir.toString()
        ));
        process = processBuilder.start();
        stdin = new BufferedWriter(new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8));
        stdout = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
        drainStderr(process.getErrorStream());
    }

    private String readResponseLine() throws IOException {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(properties.getTimeoutSeconds());
        while (System.nanoTime() < deadline) {
            if (stdout.ready()) {
                String line = stdout.readLine();
                if (line == null) {
                    restartProcess();
                    throw new BusinessException("Python bridge exited");
                }
                return line;
            }
            if (process == null || !process.isAlive()) {
                restartProcess();
                throw new BusinessException("Python bridge exited");
            }
            sleepQuietly(10);
        }
        restartProcess();
        throw new BusinessException("Python execution timed out");
    }

    private void drainStderr(InputStream inputStream) {
        Thread thread = new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    synchronized (stderrBuffer) {
                        stderrBuffer.append(line).append('\n');
                        if (stderrBuffer.length() > 8192) {
                            stderrBuffer.delete(0, stderrBuffer.length() - 8192);
                        }
                    }
                }
            } catch (IOException ignored) {
            }
        }, "python-bridge-stderr");
        thread.setDaemon(true);
        thread.start();
    }

    private String recentStderr() {
        synchronized (stderrBuffer) {
            return stderrBuffer.toString();
        }
    }

    private void restartProcess() {
        if (process != null) {
            process.destroy();
            try {
                if (!process.waitFor(2, TimeUnit.SECONDS)) {
                    process.destroyForcibly();
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                process.destroyForcibly();
            }
        }
        process = null;
        stdin = null;
        stdout = null;
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new BusinessException("Python execution interrupted");
        }
    }
}
