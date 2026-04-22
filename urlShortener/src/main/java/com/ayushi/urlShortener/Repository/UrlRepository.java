package com.ayushi.urlShortener.Repository;

import com.ayushi.urlShortener.Entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<UrlMapping,Long> {

    public Optional<UrlMapping> findByShortCode(String shortcode);
}

