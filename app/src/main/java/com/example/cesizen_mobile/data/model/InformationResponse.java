package com.example.cesizen_mobile.data.model;

import java.util.List;
import java.util.UUID;

public class InformationResponse {
    private UUID informationId;
    private String title;
    private String type;
    private String author;
    private String slug;
    private List<String> tags;
    private UUID categoryId;
    private String categoryName;
    private String createdAt;
    private String content;
    private String videoUrl;
    private String pdfUrl;

    public UUID getInformationId() { return informationId; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getAuthor() { return author; }
    public String getSlug() { return slug; }
    public List<String> getTags() { return tags; }
    public UUID getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }
    public String getCreatedAt() { return createdAt; }
    public String getContent() { return content; }
    public String getVideoUrl() { return videoUrl; }
    public String getPdfUrl() { return pdfUrl; }
}
