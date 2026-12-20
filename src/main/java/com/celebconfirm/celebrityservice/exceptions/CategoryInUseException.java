package com.celebconfirm.celebrityservice.exceptions;

public class CategoryInUseException extends RuntimeException {

    public CategoryInUseException(Long id) {
        super("Category " + id + " is still used by celebrities");
    }
}
