package com.korshunova.triangle.exception;

/**
 * Thrown when a value typed by the user is not a positive integer.
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
