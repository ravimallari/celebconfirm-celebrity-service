package com.celebconfirm.celebrityservice.services.celebrity;

import com.celebconfirm.celebrityservice.exceptions.CelebrityNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.DuplicateEmailException;
import com.celebconfirm.celebrityservice.exceptions.ProfileHasBookingsException;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.BookingRepo;
import com.celebconfirm.celebrityservice.repos.CelebrityRepo;
import com.celebconfirm.celebrityservice.repos.ProfileRepo;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@ConditionalOnProperty(name = "celebrity.source", havingValue = "db", matchIfMissing = true)
public class StorageCelebrityService implements ICelebrityService {

    private final CelebrityRepo celebrityRepo;
    private final ProfileRepo profileRepo;
    private final BookingRepo bookingRepo;

    public StorageCelebrityService(CelebrityRepo celebrityRepo, ProfileRepo profileRepo,
                                   BookingRepo bookingRepo) {
        this.celebrityRepo = celebrityRepo;
        this.profileRepo = profileRepo;
        this.bookingRepo = bookingRepo;
    }

    @Override
    public List<Celebrity> getAllCelebrities(String city) {
        return city == null ? celebrityRepo.findAll() : celebrityRepo.findByCityIgnoreCase(city);
    }

    @Override
    public Celebrity getCelebrityById(UUID id) {
        return celebrityRepo.findById(id).orElseThrow(() -> new CelebrityNotFoundException(id));
    }

    @Override
    public Celebrity createCelebrity(Celebrity celebrity) {
        if (profileRepo.existsByEmail(celebrity.getEmail())) {
            throw new DuplicateEmailException(celebrity.getEmail());
        }
        celebrity.setStatus(Status.ACTIVE);
        return celebrityRepo.save(celebrity);
    }

    @Override
    public Celebrity replaceCelebrity(UUID id, Celebrity celebrity) {
        Celebrity existing = getCelebrityById(id);
        if (profileRepo.existsByEmailAndIdNot(celebrity.getEmail(), id)) {
            throw new DuplicateEmailException(celebrity.getEmail());
        }
        existing.setName(celebrity.getName());
        existing.setEmail(celebrity.getEmail());
        existing.setBio(celebrity.getBio());
        existing.setCity(celebrity.getCity());
        existing.setBaseRatePerHour(celebrity.getBaseRatePerHour());
        existing.setProfileImageUrl(celebrity.getProfileImageUrl());
        existing.setCategory(celebrity.getCategory());
        return celebrityRepo.save(existing);
    }

    @Override
    public void deleteCelebrity(UUID id) {
        if (!celebrityRepo.existsById(id)) {
            throw new CelebrityNotFoundException(id);
        }
        if (bookingRepo.existsByCelebrity_Id(id)) {
            throw new ProfileHasBookingsException(id);
        }
        celebrityRepo.deleteById(id);
    }

    @Override
    public boolean existsByCategoryId(UUID categoryId) {
        return celebrityRepo.existsByCategory_Id(categoryId);
    }
}
