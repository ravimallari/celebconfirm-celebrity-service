package com.celebconfirm.celebrityservice.services;

import com.celebconfirm.celebrityservice.exceptions.CategoryNotFoundException;
import com.celebconfirm.celebrityservice.exceptions.InvalidRequestException;
import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.CategoryRepo;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@ConditionalOnExpression("'${celebrity.source:db}' != 'memory'")
public class StorageCategoryService implements ICategoryService {

    private final CategoryRepo categoryRepo;

    public StorageCategoryService(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public List<CelebrityCategory> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public CelebrityCategory getCategoryById(Long id) {
        return categoryRepo.findById(id).orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Override
    public CelebrityCategory createCategory(CelebrityCategory category) {
        if (categoryRepo.existsByName(category.getName())) {
            throw new InvalidRequestException("Category " + category.getName() + " already exists");
        }
        category.setStatus(Status.ACTIVE);
        return categoryRepo.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        if (!categoryRepo.existsById(id)) {
            throw new CategoryNotFoundException(id);
        }
        categoryRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Celebrity> getCelebritiesByCategory(Long id) {
        return new ArrayList<>(getCategoryById(id).getCelebrities());
    }
}
