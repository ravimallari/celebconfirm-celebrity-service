package com.celebconfirm.celebrityservice.exceptions;

import java.util.UUID;

public class CategoryInUseException extends RuntimeException {

    public CategoryInUseException(UUID id) {
        super("Category " + id + " is still used by celebrities");
    }
}
