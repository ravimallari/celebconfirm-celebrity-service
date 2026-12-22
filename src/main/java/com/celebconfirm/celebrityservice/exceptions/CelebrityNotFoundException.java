package com.celebconfirm.celebrityservice.exceptions;

import java.util.UUID;

public class CelebrityNotFoundException extends RuntimeException {

    public CelebrityNotFoundException(UUID id) {
        super("Celebrity " + id + " not found");
    }
}
