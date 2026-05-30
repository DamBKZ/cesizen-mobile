package com.example.cesizen_mobile.data.model;

import java.util.UUID;

public class CategoryResponse {
    private UUID categoryId;
    private String name;
    private String description;
    private String createdAt;

    public UUID getCategoryId() { return categoryId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCreatedAt() { return createdAt; }
}
