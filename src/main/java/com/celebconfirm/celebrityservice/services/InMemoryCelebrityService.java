package com.celebconfirm.celebrityservice.services;

import com.celebconfirm.celebrityservice.exceptions.CelebrityNotFoundException;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.Status;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@ConditionalOnProperty(name = "celebrity.source", havingValue = "memory", matchIfMissing = true)
public class InMemoryCelebrityService implements ICelebrityService {

    private final Map<Long, Celebrity> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    @Override
    public List<Celebrity> getAllCelebrities(String city) {
        List<Celebrity> result = new ArrayList<>();
        for (Celebrity celebrity : store.values()) {
            if (city == null || city.equalsIgnoreCase(celebrity.getCity())) {
                result.add(celebrity);
            }
        }
        return result;
    }

    @Override
    public Celebrity getCelebrityById(Long id) {
        Celebrity celebrity = store.get(id);
        if (celebrity == null) {
            throw new CelebrityNotFoundException(id);
        }
        return celebrity;
    }

    @Override
    public Celebrity createCelebrity(Celebrity celebrity) {
        celebrity.setId(idGenerator.incrementAndGet());
        celebrity.setCreatedAt(new Date());
        celebrity.setLastUpdatedAt(new Date());
        celebrity.setStatus(Status.ACTIVE);
        store.put(celebrity.getId(), celebrity);
        return celebrity;
    }

    @Override
    public Celebrity replaceCelebrity(Long id, Celebrity celebrity) {
        Celebrity existing = getCelebrityById(id);
        celebrity.setId(id);
        celebrity.setCreatedAt(existing.getCreatedAt());
        celebrity.setLastUpdatedAt(new Date());
        celebrity.setStatus(Status.ACTIVE);
        store.put(id, celebrity);
        return celebrity;
    }

    @Override
    public void deleteCelebrity(Long id) {
        if (store.remove(id) == null) {
            throw new CelebrityNotFoundException(id);
        }
    }

    @Override
    public boolean existsByCategoryId(Long categoryId) {
        return store.values().stream()
                .anyMatch(c -> c.getCategory() != null && categoryId.equals(c.getCategory().getId()));
    }
}
