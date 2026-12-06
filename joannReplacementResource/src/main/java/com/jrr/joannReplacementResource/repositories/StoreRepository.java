package com.jrr.joannReplacementResource.repositories;

import com.jrr.joannReplacementResource.models.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Integer> {
}
