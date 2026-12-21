package com.celebconfirm.celebrityservice.services;

import com.celebconfirm.celebrityservice.exceptions.CelebrityNotFoundException;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.CelebrityRepo;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@ConditionalOnProperty(name = "celebrity.source", havingValue = "db", matchIfMissing = true)
public class StorageCelebrityService implements ICelebrityService {

    private final CelebrityRepo celebrityRepo;

    public StorageCelebrityService(CelebrityRepo celebrityRepo) {
        this.celebrityRepo = celebrityRepo;
    }

    @Override
    public List<Celebrity> getAllCelebrities(String city) {
        return city == null ? celebrityRepo.findAll() : celebrityRepo.findByCityIgnoreCase(city);
    }

    @Override
    public Celebrity getCelebrityById(Long id) {
        return celebrityRepo.findById(id).orElseThrow(() -> new CelebrityNotFoundException(id));
    }

    @Override
    public Celebrity createCelebrity(Celebrity celebrity) {
        celebrity.setStatus(Status.ACTIVE);
        return celebrityRepo.save(celebrity);
    }

    @Override
    public Celebrity replaceCelebrity(Long id, Celebrity celebrity) {
        Celebrity existing = getCelebrityById(id);
        existing.setName(celebrity.getName());
        existing.setBio(celebrity.getBio());
        existing.setCity(celebrity.getCity());
        existing.setBaseRatePerHour(celebrity.getBaseRatePerHour());
        existing.setProfileImageUrl(celebrity.getProfileImageUrl());
        existing.setCategory(celebrity.getCategory());
        return celebrityRepo.save(existing);
    }

    @Override
    public void deleteCelebrity(Long id) {
        if (!celebrityRepo.existsById(id)) {
            throw new CelebrityNotFoundException(id);
        }
        celebrityRepo.deleteById(id);
    }

    @Override
    public boolean existsByCategoryId(Long categoryId) {
        return celebrityRepo.existsByCategory_Id(categoryId);
    }
}
