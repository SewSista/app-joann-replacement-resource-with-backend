package com.jrr.joannReplacementResource.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoryDTO {

    @NotBlank(message="Category type is required.")
    @Size(min=2, max=60, message="Store name must be 2-60 characters long.")
    private String category;

    public CategoryDTO(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
