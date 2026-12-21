package com.celebconfirm.celebrityservice.repos;

import com.celebconfirm.celebrityservice.models.Celebrity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CelebrityRepo extends JpaRepository<Celebrity, Long> {

    List<Celebrity> findByCityIgnoreCase(String city);

    boolean existsByCategory_Id(Long categoryId);
}
