package br.com.luan.urlshortener.modules.url.encoders;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class Base62EncoderTest {

    @Test
    public void the_number_0_becomes_the_first_symbol_of_the_alphabet() {
        var result = Base62Encoder.encode(0L);
        assertThat(result).isEqualTo("0");
    }

    @Test
    public void the_number_60_becomes_the_penultimate_symbol_of_the_alphabet() {
        var result = Base62Encoder.encode(60L);
        assertThat(result).isEqualTo("Y");
    }

    @Test
    public void the_number_62_becomes_the_two_symbols_of_the_alphabet() {
        var result = Base62Encoder.encode(62L);
        assertThat(result).isEqualTo("10");
    }

    @Test
    public void the_number_125_keeps_the_symbols_in_the_right_order() {
        var result = Base62Encoder.encode(125L);
        assertThat(result).isEqualTo("21");
    }

}
