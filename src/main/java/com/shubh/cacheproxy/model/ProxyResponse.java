package com.shubh.cacheproxy.model;

public class ProxyResponse {
    private int statusCode;
    private String body;
    private long responseTime;
    private boolean fromCache;

    // Constructor
    public ProxyResponse(int statusCode, String body, long responseTime, boolean fromCache) {
        this.statusCode = statusCode;
        this.body = body;
        this.responseTime = responseTime;
        this.fromCache = fromCache;
    }

    // Getters and Setters
    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public long getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(long responseTime) {
        this.responseTime = responseTime;
    }

    public boolean isFromCache() {
        return fromCache;
    }

    public void setFromCache(boolean fromCache) {
        this.fromCache = fromCache;
    }
}