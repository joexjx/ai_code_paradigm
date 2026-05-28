package com.example.app.entity.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class CreateExampleItemRequest {
    @NotBlank
    @Size(max = 128)
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
