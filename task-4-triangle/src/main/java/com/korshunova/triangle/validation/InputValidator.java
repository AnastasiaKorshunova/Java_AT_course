package com.korshunova.triangle.validation;

import com.korshunova.triangle.exception.InvalidInputException;

import java.util.regex.Pattern;

/**
 * Converts raw console input into a triangle side length.
 * Only natural numbers 1..Integer.MAX_VALUE written with decimal digits are accepted
 * (an optional leading '+' is allowed, surrounding whitespace is ignored).
 */
public final class InputValidator {

    private static final Pattern INTEGER = Pattern.compile("[+-]?\\d+");

    private InputValidator() {
    }

    /**
     * @param raw text entered by the user
     * @return the side length, always &gt;= 1
     * @throws InvalidInputException if the text is empty, not an integer, not positive or too large
     */
    public static int parseSide(String raw) throws InvalidInputException {
        if (raw == null || raw.isBlank()) {
            throw new InvalidInputException("Value must not be empty.");
        }
        String value = raw.trim();
        if (!INTEGER.matcher(value).matches()) {
            throw new InvalidInputException("'" + value + "' is not an integer number.");
        }
        int side;
        try {
            side = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            if (value.startsWith("-")) {
                throw new InvalidInputException("'" + value + "' is not a positive number.");
            }
            throw new InvalidInputException("'" + value + "' is too large (max " + Integer.MAX_VALUE + ").");
        }
        if (side <= 0) {
            throw new InvalidInputException("'" + value + "' is not a positive number.");
        }
        return side;
    }
}
