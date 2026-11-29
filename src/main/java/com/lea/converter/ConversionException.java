package com.lea.converter;

/**
 * Custom exception used when a validation or conversion error occurs 
 */
public class ConversionException extends Exception {

    /**
     * Creates a conversion exception with a message.
     * @param message error description
     */
    public ConversionException(String message) {
        super(message);
    }

    /**
     * Creates a conversion exception with a message and an underlying cause 
     * @param message error description 
     * @param cause original exception 
     */
    public ConversionException(String message, Throwable cause) {
        super(message, cause);
    }
}