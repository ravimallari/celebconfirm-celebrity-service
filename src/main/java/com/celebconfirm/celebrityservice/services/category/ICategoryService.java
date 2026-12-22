package com.celebconfirm.celebrityservice.services.category;

import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;

import java.util.List;
import java.util.UUID;

public interface ICategoryService {
    List<CelebrityCategory> getAllCategories();

    CelebrityCategory getCategoryById(UUID id);

    CelebrityCategory createCategory(CelebrityCategory category);

    void deleteCategory(UUID id);

    List<Celebrity> getCelebritiesByCategory(UUID id);
}
