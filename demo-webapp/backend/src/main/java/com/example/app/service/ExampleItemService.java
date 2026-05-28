package com.example.app.service;

import com.example.app.common.PageResult;
import com.example.app.entity.ExampleItem;
import com.example.app.entity.dto.CreateExampleItemRequest;
import com.example.app.entity.dto.ExampleItemQuery;
import com.example.app.mapper.ExampleItemMapper;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ExampleItemService {
    private final ExampleItemMapper mapper;

    public ExampleItemService(ExampleItemMapper mapper) {
        this.mapper = mapper;
    }

    public PageResult<ExampleItem> findByPage(ExampleItemQuery query) {
        List<ExampleItem> list = mapper.findByPage(query);
        long total = mapper.countByPage(query);
        return new PageResult<>(list, total, query.getPage(), query.getSize());
    }

    public void create(CreateExampleItemRequest request) {
        ExampleItem item = new ExampleItem();
        item.setName(request.getName());
        item.setStatus("ACTIVE");
        mapper.insert(item);
    }
}
