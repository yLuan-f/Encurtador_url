package br.com.luan.urlshortener.modules.url.services;

import br.com.luan.urlshortener.modules.url.encoders.Base62Encoder;
import br.com.luan.urlshortener.modules.url.entities.UrlEntity;
import br.com.luan.urlshortener.modules.url.repositories.UrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
public class UrlShortCodeService {

    private final UrlRepository urlRepository;

    public UrlShortCodeService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    @Transactional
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

    private String generateTemporaryCode() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
