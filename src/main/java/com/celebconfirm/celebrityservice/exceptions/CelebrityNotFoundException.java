package com.celebconfirm.celebrityservice.exceptions;

public class CelebrityNotFoundException extends RuntimeException {

    public CelebrityNotFoundException(Long id) {
        super("Celebrity " + id + " not found");
    }
}
