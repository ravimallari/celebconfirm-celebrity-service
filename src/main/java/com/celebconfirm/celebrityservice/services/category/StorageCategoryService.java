package com.celebconfirm.celebrityservice.services.category;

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
import java.util.UUID;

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
    public CelebrityCategory getCategoryById(UUID id) {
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
    public void deleteCategory(UUID id) {
        if (!categoryRepo.existsById(id)) {
            throw new CategoryNotFoundException(id);
        }
        categoryRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Celebrity> getCelebritiesByCategory(UUID id) {
        return new ArrayList<>(getCategoryById(id).getCelebrities());
    }
}
