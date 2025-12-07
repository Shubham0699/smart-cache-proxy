package com.shubh.cacheproxy.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shubh.cacheproxy.service.CacheStatsService;

@RestController
@RequestMapping("/cache")
public class CacheAdminController {

    @Autowired
    private CacheStatsService statsService;

    @Autowired
    private CacheManager cacheManager;

    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalRequests", statsService.getTotal());
        stats.put("cacheHits", statsService.getHits());
        stats.put("cacheMisses", statsService.getMisses());
        stats.put("hitRate", String.format("%.2f%%", statsService.getHitRate()));
        return stats;
    }

    @DeleteMapping("/clear")
    public Map<String, String> clearCache() {
        cacheManager.getCacheNames()
            .forEach(cacheName -> cacheManager.getCache(cacheName).clear());
        
        statsService.reset();
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "Cache cleared successfully");
        return response;
    }
}