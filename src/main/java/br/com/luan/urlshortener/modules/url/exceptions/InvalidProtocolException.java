package br.com.luan.urlshortener.modules.url.exceptions;

public class InvalidProtocolException extends RuntimeException {
    public InvalidProtocolException(String message) {
        super(message);
    }
}
