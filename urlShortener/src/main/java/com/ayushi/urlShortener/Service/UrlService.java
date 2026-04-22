package com.ayushi.urlShortener.Service;

public interface UrlService {
    String createShortUrl(String originalUrl);
    String getOriginalUrl(String shortCode);
}
