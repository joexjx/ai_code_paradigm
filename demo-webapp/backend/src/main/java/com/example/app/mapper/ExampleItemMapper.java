package com.example.app.mapper;

import com.example.app.entity.ExampleItem;
import com.example.app.entity.dto.ExampleItemQuery;
import java.util.List;

public interface ExampleItemMapper {
    List<ExampleItem> findByPage(ExampleItemQuery query);

    long countByPage(ExampleItemQuery query);

    int insert(ExampleItem item);
}
