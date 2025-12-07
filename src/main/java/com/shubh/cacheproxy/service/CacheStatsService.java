package com.shubh.cacheproxy.service;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class CacheStatsService {
    
    private final AtomicLong cacheHits = new AtomicLong(0);
    private final AtomicLong cacheMisses = new AtomicLong(0);

    public void recordHit() {
        cacheHits.incrementAndGet();
    }

    public void recordMiss() {
        cacheMisses.incrementAndGet();
    }

    public long getHits() {
        return cacheHits.get();
    }

    public long getMisses() {
        return cacheMisses.get();
    }

    public long getTotal() {
        return cacheHits.get() + cacheMisses.get();
    }

    public double getHitRate() {
        long total = getTotal();
        return total == 0 ? 0 : (double) cacheHits.get() / total * 100;
    }

    public void reset() {
        cacheHits.set(0);
        cacheMisses.set(0);
    }
}