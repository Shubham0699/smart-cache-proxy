package com.shubh.cacheproxy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shubh.cacheproxy.model.ProxyResponse;
import com.shubh.cacheproxy.service.CacheStatsService;
import com.shubh.cacheproxy.service.ProxyService;

@RestController
@RequestMapping("/proxy")
public class ProxyController {

    @Autowired
    private ProxyService proxyService;

    @Autowired
    private CacheStatsService statsService;

    @Autowired
    private CacheManager cacheManager;

    @GetMapping
    public ProxyResponse proxyRequest(@RequestParam String path) {
        System.out.println("Received request for path: " + path);
        
        // Check if it's in cache
        Cache cache = cacheManager.getCache("api-cache");
        boolean inCache = cache != null && cache.get(path) != null;
        
        if (inCache) {
            System.out.println("CACHE HIT for path: " + path);
            statsService.recordHit();
        } else {
            System.out.println("CACHE MISS for path: " + path);
        }
        
        ProxyResponse response = proxyService.forwardRequest(path);
        response.setFromCache(inCache);
        
        return response;
    }
}