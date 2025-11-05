package com.application.jobmanagement.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.application.jobmanagement.service.UrlShortenerService;

@RestController
@RequestMapping("/api/url")
public class UrlShortenerController {

	private final UrlShortenerService urlShortenerService;

	public UrlShortenerController(UrlShortenerService urlShortenerService) {
		this.urlShortenerService = urlShortenerService;
	}
	
	@PostMapping("/shorten")
	public void shortUrl(@RequestParam String longUrl) {
		urlShortenerService.shortenUrl(longUrl);
	}
	
	
	
	
}
