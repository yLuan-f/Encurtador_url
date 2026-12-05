package br.com.luan.urlshortener.modules.url.dtos;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


public class ShortUrlRequestTest {

    @Test
    public void an_ftp_url_has_one_violation  () {
        var originalUrl = "ftp://www.example.com";
        var shortUrlRequest = new ShortUrlRequest(originalUrl);
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var violations = validator.validate(shortUrlRequest);

        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .containsExactly("São aceitos apenas formatos: http:// e https://");
    }

    @Test
    public void a_valid_https_url_has_no_violations() {
        var originalUrl = "https://www.example.com";
        var shortUrlRequest = new ShortUrlRequest(originalUrl);
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var violations = validator.validate(shortUrlRequest);

        assertThat(violations).isEmpty();
    }

    @Test
    public void an_empty_url_has_two_violations() {
        var originalUrl = "";
        var shortUrlRequest = new ShortUrlRequest(originalUrl);
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var violations = validator.validate(shortUrlRequest);

        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .containsExactlyInAnyOrder(
                        "A URL original é obrigatória", "São aceitos apenas formatos: http:// e https://");
    }

    @Test
    public void a_null_url_has_one_violations() {
        var shortUrlRequest = new ShortUrlRequest(null);
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var violations = validator.validate(shortUrlRequest);

        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .containsExactly("A URL original é obrigatória");
    }

    @Test
    public void a_url_without_protocol_has_one_violation() {
        var originalUrl = "www.example.com";
        var shortUrlRequest = new ShortUrlRequest(originalUrl);
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var violations = validator.validate(shortUrlRequest);

        assertThat(violations)
                .extracting(ConstraintViolation::getMessage)
                .containsExactly("São aceitos apenas formatos: http:// e https://");
    }

    @Test
    public void an_upper_case_protocol_url_has_no_violations() {
        var originalUrl = "HTTPS://www.example.com";
        var shortUrlRequest = new ShortUrlRequest(originalUrl);
        var validator = Validation.buildDefaultValidatorFactory().getValidator();
        var violations = validator.validate(shortUrlRequest);

        assertThat(violations).isEmpty();
    }
}
