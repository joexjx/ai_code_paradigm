package com.example.app.entity.vo;

public class PythonCallResult {
    private final boolean success;
    private final int exitCode;
    private final Object data;
    private final String stdout;
    private final String stderr;
    private final long durationMillis;

    public PythonCallResult(boolean success, int exitCode, Object data, String stdout, String stderr, long durationMillis) {
        this.success = success;
        this.exitCode = exitCode;
        this.data = data;
        this.stdout = stdout;
        this.stderr = stderr;
        this.durationMillis = durationMillis;
    }

    public boolean isSuccess() {
        return success;
    }

    public int getExitCode() {
        return exitCode;
    }

    public Object getData() {
        return data;
    }

    public String getStdout() {
        return stdout;
    }

    public String getStderr() {
        return stderr;
    }

    public long getDurationMillis() {
        return durationMillis;
    }
}
