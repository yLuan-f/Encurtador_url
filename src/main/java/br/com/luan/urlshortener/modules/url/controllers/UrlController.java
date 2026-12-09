package br.com.luan.urlshortener.modules.url.controllers;

import br.com.luan.urlshortener.modules.url.dtos.ShortUrlRequest;
import br.com.luan.urlshortener.modules.url.dtos.ShortUrlResponse;
import br.com.luan.urlshortener.modules.url.exceptions.JsonWithoutAUrlFieldException;
import br.com.luan.urlshortener.modules.url.services.UrlShortCodeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/url")
@RestController
public class UrlController {

    private final UrlShortCodeService urlShortCodeService;

    public UrlController(UrlShortCodeService urlShortCodeService) {
        this.urlShortCodeService = urlShortCodeService;
    }

    @PostMapping("/shorten")
    @ResponseStatus(HttpStatus.CREATED)
    public ShortUrlResponse shortenUrl(@RequestBody @Valid ShortUrlRequest request) {
        if (request == null || request.originalUrl() == null) {
            throw new JsonWithoutAUrlFieldException("O campo 'originalUrl' é obrigatório no JSON de requisição.");
        }
        return urlShortCodeService.createUrl(request.originalUrl());
    }
}
