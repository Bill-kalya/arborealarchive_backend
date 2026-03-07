package com.kalya.arborealarchive_backend.repository;

import com.kalya.arborealarchive_backend.entity.FoodDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodDetailsRepository extends JpaRepository<FoodDetailsEntity, Long> {
}

