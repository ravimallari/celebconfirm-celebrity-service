package com.celebconfirm.celebrityservice.services;

import com.celebconfirm.celebrityservice.models.Celebrity;

import java.util.List;

public interface ICelebrityService {
    List<Celebrity> getAllCelebrities(String city);

    Celebrity getCelebrityById(Long id);

    Celebrity createCelebrity(Celebrity celebrity);

    Celebrity replaceCelebrity(Long id, Celebrity celebrity);

    boolean deleteCelebrity(Long id);

    boolean existsByCategoryId(Long categoryId);
}
