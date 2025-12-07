package com.shubh.cacheproxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching  // ← Add this line
public class SmartCacheProxyApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartCacheProxyApplication.class, args);
	}

}