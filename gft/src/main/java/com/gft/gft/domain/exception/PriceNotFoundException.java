package com.gft.gft.domain.exception;

public class PriceNotFoundException extends RuntimeException {

    public PriceNotFoundException() {
        super("No se encontró un precio aplicable");
    }
}
