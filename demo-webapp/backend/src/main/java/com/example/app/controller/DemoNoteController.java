package com.example.app.controller;

import com.example.app.common.Result;
import com.example.app.entity.dto.CreateDemoNoteRequest;
import com.example.app.entity.vo.DemoNoteVO;
import com.example.app.service.DemoNoteService;
import java.util.List;
import javax.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notes")
public class DemoNoteController {
    private final DemoNoteService demoNoteService;

    public DemoNoteController(DemoNoteService demoNoteService) {
        this.demoNoteService = demoNoteService;
    }

    @GetMapping
    public Result<List<DemoNoteVO>> list() {
        return Result.success(demoNoteService.findRecent());
    }

    @PostMapping
    public Result<DemoNoteVO> create(@Valid @RequestBody CreateDemoNoteRequest request) {
        return Result.success(demoNoteService.create(request));
    }
}
