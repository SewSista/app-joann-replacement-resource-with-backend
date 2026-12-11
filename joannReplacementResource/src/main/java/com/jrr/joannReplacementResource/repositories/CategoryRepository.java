package com.jrr.joannReplacementResource.repositories;

import com.jrr.joannReplacementResource.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
