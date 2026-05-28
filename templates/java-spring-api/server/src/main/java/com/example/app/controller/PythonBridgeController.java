package com.example.app.controller;

import com.example.app.common.Result;
import com.example.app.entity.dto.PythonCallRequest;
import com.example.app.entity.vo.PythonCallResult;
import com.example.app.service.PythonBridgeService;
import javax.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/python")
public class PythonBridgeController {
    private final PythonBridgeService pythonBridgeService;

    public PythonBridgeController(PythonBridgeService pythonBridgeService) {
        this.pythonBridgeService = pythonBridgeService;
    }

    @PostMapping("/call")
    public Result<PythonCallResult> call(@Valid @RequestBody PythonCallRequest request) {
        return Result.success(pythonBridgeService.call(request));
    }
}
