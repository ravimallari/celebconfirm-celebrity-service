package com.celebconfirm.celebrityservice.repos;

import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CategoryRepo extends JpaRepository<CelebrityCategory, UUID> {

    boolean existsByName(String name);
}
