package com.anastasis.minilink.entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// I use JpaRepository for save(), findAll(), deleteById() 
public interface UrlRepository extends JpaRepository<UrlMapping, Long> {

    // Find UrlMapping from shortCode
    Optional<UrlMapping> findByShortCode(String shortCode);

    List<UrlMapping> getAllByClickCount(int clickCount);
}
