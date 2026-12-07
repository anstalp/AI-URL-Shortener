package com.anastasis.minilink.controller;

import com.anastasis.minilink.UrlRequestDto;
import com.anastasis.minilink.entity.UrlMapping;
import com.anastasis.minilink.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;


@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    // Create a new short URL from the validated request payload
    @PostMapping("/api/urls")
    public ResponseEntity<?> createShortUrl(@Valid @RequestBody UrlRequestDto request){
        String originalUrl = request.getOriginalUrl();
        String customAlias = request.getCustomAlias();

        try {
            // Authorize URL shortening and persistence to the service layer
            UrlMapping savedUrl = urlService.shortenUrl(originalUrl, customAlias);
            return ResponseEntity.ok(savedUrl);
        } catch (RuntimeException e) {
            // Return a 400 Bad Request if validation or alias creation fails
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Resolve a short code and redirect the client to the original URL
    @GetMapping("/{shortCode}")
    public void redirectToOriginal( @PathVariable String shortCode, HttpServletResponse response) throws IOException {

        UrlMapping mapping = urlService.getLink(shortCode);
        String originalUrl = mapping.getOriginalUrl();
        
        // Issue an HTTP redirect to the stored destination
        response.sendRedirect(originalUrl);
    }

    // Retrieve all stored URL mappings
    @GetMapping("/api/urls")
    public List<UrlMapping> getAllUrls() {
        return urlService.getAllLinks();
    }


}
