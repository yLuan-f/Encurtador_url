package br.com.luan.urlshortener.modules.url.exceptions;

public class EmptyUrlException extends RuntimeException {
    public EmptyUrlException(String message) {
        super(message);
    }
}
