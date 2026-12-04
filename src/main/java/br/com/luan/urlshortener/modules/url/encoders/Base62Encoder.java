package br.com.luan.urlshortener.modules.url.encoders;

import java.util.UUID;

public class Base62Encoder {

    private static final String BASE62_CHARACTERS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";


    public static String encode(Long number) {
        var code = new StringBuilder();

        if (number.equals(0L)) {
            return "0";
        }

        while (number > 0) {
            long last = number % 62;
            code.append(BASE62_CHARACTERS.charAt((int) last));
            number = number / 62;
        }

        return code.reverse().toString();
    }
}
