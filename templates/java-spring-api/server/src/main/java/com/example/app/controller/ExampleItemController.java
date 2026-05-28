package com.example.app.controller;

import com.example.app.common.PageResult;
import com.example.app.common.Result;
import com.example.app.entity.ExampleItem;
import com.example.app.entity.dto.CreateExampleItemRequest;
import com.example.app.entity.dto.ExampleItemQuery;
import com.example.app.service.ExampleItemService;
import javax.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/example-items")
public class ExampleItemController {
    private final ExampleItemService service;

    public ExampleItemController(ExampleItemService service) {
        this.service = service;
    }

    @GetMapping
    public Result<PageResult<ExampleItem>> list(ExampleItemQuery query) {
        return Result.success(service.findByPage(query));
    }

    @PostMapping
    public Result<Void> create(@Valid @RequestBody CreateExampleItemRequest request) {
        service.create(request);
        return Result.success();
    }
}
