package br.com.luan.urlshortener.modules.url.controllers;

import br.com.luan.urlshortener.modules.url.dtos.ShortUrlRequest;
import br.com.luan.urlshortener.modules.url.dtos.ShortUrlResponse;
import br.com.luan.urlshortener.modules.url.services.UrlShortCodeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlShortCodeService urlShortCodeService;

    public UrlController(UrlShortCodeService urlShortCodeService) {
        this.urlShortCodeService = urlShortCodeService;
    }

    @PostMapping("/url/shorten")
    @ResponseStatus(HttpStatus.CREATED)
    public ShortUrlResponse shortenUrl(@RequestBody @Valid ShortUrlRequest request) {
        return urlShortCodeService.createUrl(request.originalUrl());
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {
        var destinyUrl = urlShortCodeService.findUrlByShortCode(shortCode);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(destinyUrl))
                .build();
    }
}
