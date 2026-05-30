package com.example.cesizen_mobile.data.model;

public class DiagnosticHistoryResponse {
    private String surveyId;
    private int score;
    private String riskLevel;
    private String createdAt;

    public String getSurveyId() { return surveyId; }
    public int getScore() { return score; }
    public String getRiskLevel() { return riskLevel; }
    public String getCreatedAt() { return createdAt; }
}
