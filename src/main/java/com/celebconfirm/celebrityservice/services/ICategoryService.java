package com.celebconfirm.celebrityservice.services;

import com.celebconfirm.celebrityservice.models.CelebrityCategory;

import java.util.List;

public interface ICategoryService {
    List<CelebrityCategory> getAllCategories();

    CelebrityCategory getCategoryById(Long id);

    CelebrityCategory createCategory(CelebrityCategory category);

    boolean deleteCategory(Long id);
}
