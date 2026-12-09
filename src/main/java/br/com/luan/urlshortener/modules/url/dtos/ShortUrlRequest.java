package br.com.luan.urlshortener.modules.url.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;

public record ShortUrlRequest(@Valid
                              @NotBlank(message = "A URL original é obrigatória")
                              @URL(regexp = "^(http|https)://.*", message = "São aceitos apenas formatos: http:// e https://", flags = Pattern.Flag.CASE_INSENSITIVE)
                              String originalUrl) { }