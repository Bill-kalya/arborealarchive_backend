package com.kalya.arborealarchive_backend.repository;

import com.kalya.arborealarchive_backend.entity.TreeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TreeRepository extends JpaRepository<TreeEntity, Long> {
}
