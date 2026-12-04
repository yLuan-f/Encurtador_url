package br.com.luan.urlshortener.modules.url.services;

import br.com.luan.urlshortener.modules.url.encoders.Base62Encoder;
import br.com.luan.urlshortener.modules.url.repositories.UrlRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(UrlShortCodeService.class)
public class UrlShortCodeServiceTest {

    @Autowired
    UrlRepository urlRepository;

    @Autowired
    UrlShortCodeService urlShortCodeService;

    @Autowired
    TestEntityManager entityManager;

    @Test
    public void creates_a_short_code_from_the_saved_id() {
        var originalUrl = "https://www.example.com";

        var code = urlShortCodeService.createShortCode(originalUrl);
        entityManager.flush();
        entityManager.clear();

        assertThat(code).isNotNull();
        var record = urlRepository.findByShortCode(code);
        assertThat(record).isPresent();

        var expectedCode = Base62Encoder.encode(record.get().getId());
        assertThat(code).isEqualTo(expectedCode);
        assertThat(record.get().getOriginalUrl()).isEqualTo(originalUrl);
    }
}
