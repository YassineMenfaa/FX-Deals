package com.example.fxdeals.validation;

import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class IsoCurrencyValidator {
    private static final Set<String> ISO = Set.of("USD","EUR","GBP","MAD","JPY","CAD","AUD");

    public boolean isValid(String code) {
        return code != null && code.matches("[A-Z]{3}") && ISO.contains(code);
    }
}