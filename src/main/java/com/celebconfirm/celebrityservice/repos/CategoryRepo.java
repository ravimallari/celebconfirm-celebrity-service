package com.celebconfirm.celebrityservice.repos;

import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<CelebrityCategory, Long> {

    boolean existsByName(String name);
}
