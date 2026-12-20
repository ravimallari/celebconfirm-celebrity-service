package com.celebconfirm.celebrityservice.services;

import com.celebconfirm.celebrityservice.exceptions.CategoryNotFoundException;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.models.Status;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class InMemoryCategoryService implements ICategoryService {

    private final Map<Long, CelebrityCategory> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    @PostConstruct
    void seed() {
        for (String name : List.of("Actor", "Singer", "Athlete", "Influencer")) {
            CelebrityCategory category = new CelebrityCategory();
            category.setName(name);
            createCategory(category);
        }
    }

    @Override
    public List<CelebrityCategory> getAllCategories() {
        return new ArrayList<>(store.values());
    }

    @Override
    public CelebrityCategory getCategoryById(Long id) {
        CelebrityCategory category = store.get(id);
        if (category == null) {
            throw new CategoryNotFoundException(id);
        }
        return category;
    }

    @Override
    public CelebrityCategory createCategory(CelebrityCategory category) {
        category.setId(idGenerator.incrementAndGet());
        category.setCreatedAt(new Date());
        category.setLastUpdatedAt(new Date());
        category.setStatus(Status.ACTIVE);
        store.put(category.getId(), category);
        return category;
    }

    @Override
    public void deleteCategory(Long id) {
        if (store.remove(id) == null) {
            throw new CategoryNotFoundException(id);
        }
    }
}
