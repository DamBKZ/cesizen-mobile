package com.example.cesizen_mobile.data.model;

import java.util.List;
import java.util.UUID;

public class InformationRequest {
    private String type;
    private String title;
    private String author;
    private String slug;
    private List<String> tags;
    private UUID categoryId;
    private String content;
    private String videoUrl;
    private String pdfUrl;

    public InformationRequest(String type, String title, String author, String slug,
                              List<String> tags, UUID categoryId, String content,
                              String videoUrl, String pdfUrl) {
        this.type = type;
        this.title = title;
        this.author = author;
        this.slug = slug;
        this.tags = tags;
        this.categoryId = categoryId;
        this.content = content;
        this.videoUrl = videoUrl;
        this.pdfUrl = pdfUrl;
    }
}
