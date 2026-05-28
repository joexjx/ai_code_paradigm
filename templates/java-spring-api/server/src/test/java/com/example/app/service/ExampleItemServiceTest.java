package com.example.app.service;

import com.example.app.entity.dto.CreateExampleItemRequest;
import com.example.app.mapper.ExampleItemMapper;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class ExampleItemServiceTest {
    @Test
    void create_shouldInsertActiveItem() {
        ExampleItemMapper mapper = mock(ExampleItemMapper.class);
        ExampleItemService service = new ExampleItemService(mapper);
        CreateExampleItemRequest request = new CreateExampleItemRequest();
        request.setName("demo");

        service.create(request);

        ArgumentCaptor<com.example.app.entity.ExampleItem> captor =
                ArgumentCaptor.forClass(com.example.app.entity.ExampleItem.class);
        verify(mapper).insert(captor.capture());
        assertEquals("demo", captor.getValue().getName());
        assertEquals("ACTIVE", captor.getValue().getStatus());
    }
}
