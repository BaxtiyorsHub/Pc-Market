package com.example.pcmarket.repository;

import com.example.pcmarket.entity.AccessoriesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccessoriesRepository extends JpaRepository<AccessoriesEntity, String> {
}
