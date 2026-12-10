package br.com.luan.urlshortener.modules.url.services;

import br.com.luan.urlshortener.modules.url.dtos.ShortUrlResponse;
import br.com.luan.urlshortener.modules.url.encoders.Base62Encoder;
import br.com.luan.urlshortener.modules.url.entities.UrlEntity;
import br.com.luan.urlshortener.modules.url.exceptions.UrlNotFoundException;
import br.com.luan.urlshortener.modules.url.repositories.UrlRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
public class UrlShortCodeService {

    private final UrlRepository urlRepository;

    @Value("${api.domain}")
    private String baseUrl;

    public UrlShortCodeService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public String createShortCode(String originalUrl) {
        var urlEntity = new UrlEntity();
        urlEntity.setOriginalUrl(originalUrl);
        urlEntity.setShortCode(generateTemporaryCode());
        urlRepository.save(urlEntity);

        var code = Base62Encoder.encode(urlEntity.getId());
        urlEntity.setShortCode(code);
        urlRepository.save(urlEntity);

        return urlEntity.getShortCode();
    }

    @Transactional
    public ShortUrlResponse createUrl(String originalUrl) {
        var shortCode = createShortCode(originalUrl);
        var shortUrl = generateShortUrl(shortCode);

        return new ShortUrlResponse(shortCode, shortUrl);
    }

    public String findUrlByShortCode(String shortCode) {
        var urlEntity = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("URL não encontrada pelo código curto: " + shortCode));
        return urlEntity.getOriginalUrl();
    }

    private String generateTemporaryCode() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    private String generateShortUrl(String code) {
        return baseUrl + "/" + code;
    }
}
