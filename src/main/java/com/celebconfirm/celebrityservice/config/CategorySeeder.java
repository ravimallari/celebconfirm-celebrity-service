package com.celebconfirm.celebrityservice.config;

import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.models.Status;
import com.celebconfirm.celebrityservice.repos.CategoryRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConditionalOnExpression("'${celebrity.source:db}' != 'memory'")
public class CategorySeeder implements CommandLineRunner {

    private final CategoryRepo categoryRepo;

    public CategorySeeder(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public void run(String... args) {
        for (String name : List.of("Actor", "Singer", "Athlete", "Influencer")) {
            if (!categoryRepo.existsByName(name)) {
                CelebrityCategory category = new CelebrityCategory();
                category.setName(name);
                category.setStatus(Status.ACTIVE);
                categoryRepo.save(category);
            }
        }
    }
}
