package br.com.luan.urlshortener.modules.url.exceptions;

public class JsonWithoutAUrlFieldException extends RuntimeException {
    public JsonWithoutAUrlFieldException(String message) {
        super(message);
    }
}
