package com.ayushi.urlShortener.Service;

import com.ayushi.urlShortener.Entity.UrlMapping;
import com.ayushi.urlShortener.Repository.UrlRepository;
import com.ayushi.urlShortener.Util.Base62Encoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService{
    private final UrlRepository repository;

    @Override
    public String createShortUrl(String originalUrl){
        UrlMapping entity = UrlMapping.builder()
            .originalUrl(originalUrl)
            .createdAt(LocalDateTime.now())
            .clickCount(0L)
            .build();

        entity = repository.save(entity);

        String shortCode = Base62Encoder.encode(entity.getId());
        entity.setShortCode(shortCode);

        repository.save(entity);

        return shortCode;
    }

    @Override
    public String getOriginalUrl(String shortCode) {

        UrlMapping entity = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        entity.setClickCount(entity.getClickCount() + 1);
        repository.save(entity);

        return entity.getOriginalUrl();
    }
}
