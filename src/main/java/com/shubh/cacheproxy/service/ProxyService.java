package com.shubh.cacheproxy.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.shubh.cacheproxy.model.ProxyResponse;

@Service
public class ProxyService {

    @Value("${proxy.backend.base-url}")
    private String backendBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "api-cache", key = "#path")
    public ProxyResponse forwardRequest(String path) {
        long startTime = System.currentTimeMillis();
        
        try {
            String fullUrl = backendBaseUrl + path;
            System.out.println("Forwarding request to: " + fullUrl);

            String response = restTemplate.getForObject(fullUrl, String.class);
            long responseTime = System.currentTimeMillis() - startTime;

            return new ProxyResponse(200, response, responseTime, false);

        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - startTime;
            return new ProxyResponse(500, "Error: " + e.getMessage(), responseTime, false);
        }
    }
}