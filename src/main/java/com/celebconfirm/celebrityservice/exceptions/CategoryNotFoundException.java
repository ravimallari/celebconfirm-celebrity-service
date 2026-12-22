package com.celebconfirm.celebrityservice.exceptions;

import java.util.UUID;

public class CategoryNotFoundException extends RuntimeException {

    public CategoryNotFoundException(UUID id) {
        super("Category " + id + " not found");
    }
}
