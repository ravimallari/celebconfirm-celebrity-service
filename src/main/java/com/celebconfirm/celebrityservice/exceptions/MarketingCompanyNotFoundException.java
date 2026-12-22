package com.celebconfirm.celebrityservice.exceptions;

import java.util.UUID;

public class MarketingCompanyNotFoundException extends RuntimeException {

    public MarketingCompanyNotFoundException(UUID id) {
        super("Marketing company " + id + " not found");
    }
}
