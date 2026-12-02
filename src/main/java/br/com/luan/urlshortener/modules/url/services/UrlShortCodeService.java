package br.com.luan.urlshortener.modules.url.services;

import br.com.luan.urlshortener.modules.url.repositories.UrlRepository;
import org.springframework.stereotype.Service;

@Service
public class UrlShortCodeService {

    private final UrlRepository urlRepository;

    public UrlShortCodeService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }
}
