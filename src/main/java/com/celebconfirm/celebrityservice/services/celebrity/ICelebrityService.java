package com.celebconfirm.celebrityservice.services.celebrity;

import com.celebconfirm.celebrityservice.models.Celebrity;

import java.util.List;
import java.util.UUID;

public interface ICelebrityService {
    List<Celebrity> getAllCelebrities(String city);

    Celebrity getCelebrityById(UUID id);

    Celebrity createCelebrity(Celebrity celebrity);

    Celebrity replaceCelebrity(UUID id, Celebrity celebrity);

    void deleteCelebrity(UUID id);

    boolean existsByCategoryId(UUID categoryId);
}
