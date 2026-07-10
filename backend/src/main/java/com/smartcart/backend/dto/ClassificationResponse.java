package com.smartcart.backend.dto;

import java.util.List;

public class ClassificationResponse {

    private String state;
    private int confidence;
    private List<String> evidence;
    private String recommendation;

    // NEW
    private List<String> history;
    private SessionStatistics statistics;

    public ClassificationResponse() {
    }

    public ClassificationResponse(String state,
                                  int confidence,
                                  List<String> evidence,
                                  String recommendation,
                                  List<String> history,
                                  SessionStatistics statistics) {

        this.state = state;
        this.confidence = confidence;
        this.evidence = evidence;
        this.recommendation = recommendation;
        this.history = history;
        this.statistics = statistics;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getConfidence() {
        return confidence;
    }

    public void setConfidence(int confidence) {
        this.confidence = confidence;
    }

    public List<String> getEvidence() {
        return evidence;
    }

    public void setEvidence(List<String> evidence) {
        this.evidence = evidence;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public List<String> getHistory() {
        return history;
    }

    public void setHistory(List<String> history) {
        this.history = history;
    }

    public SessionStatistics getStatistics() {
        return statistics;
    }

    public void setStatistics(SessionStatistics statistics) {
        this.statistics = statistics;
    }
}