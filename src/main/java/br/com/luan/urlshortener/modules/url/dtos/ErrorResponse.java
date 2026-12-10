package br.com.luan.urlshortener.modules.url.dtos;

import java.time.Instant;

public record ErrorResponse(int status, String error, String message, Instant timestamp) { }
