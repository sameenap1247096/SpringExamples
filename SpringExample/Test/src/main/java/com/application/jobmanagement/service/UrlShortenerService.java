package com.application.jobmanagement.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class UrlShortenerService {
	
	private static final String BASE_URL="";
	private final Map<String, String> urlMapping = new HashMap<>();
    private final Map<String, String> reverseMapping = new HashMap<>();
    private int counter = 1;
    
    public String shortenUrl(String longUrl) {
        if (reverseMapping.containsKey(longUrl)) {
            return reverseMapping.get(longUrl);
        }

        String shortUrl = BASE_URL;
        urlMapping.put(shortUrl, longUrl);
        reverseMapping.put(longUrl, shortUrl);
        counter++;
        return shortUrl;
    }

}
