package com.example.app.service;

import com.example.app.config.PythonBridgeProperties;
import com.example.app.entity.dto.PythonCallRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collections;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class PythonBridgeServiceTest {
    @Test
    void call_missingRunner_shouldReturnBusinessFailure() {
        PythonBridgeProperties properties = new PythonBridgeProperties();
        properties.setBridgeRunner("missing/bridge_daemon.py");
        PythonBridgeService service = new PythonBridgeService(properties, new ObjectMapper());
        PythonCallRequest request = new PythonCallRequest();
        request.setModule("example_bridge");
        request.setPayload(Collections.singletonMap("name", "demo"));

        assertThrows(RuntimeException.class, () -> service.call(request));
    }
}
