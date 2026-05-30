package com.example.cesizen_mobile.data.model;

import java.util.Map;

public class DiagnosticSubmitRequest {
    private String userId;
    private Map<String, Boolean> answers;

    public DiagnosticSubmitRequest(String userId, Map<String, Boolean> answers) {
        this.userId = userId;
        this.answers = answers;
    }
}
