package com.example.pcmarket.repository;

import com.example.pcmarket.entity.PeripheralEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeripheralRepository extends JpaRepository<PeripheralEntity, String> {
}
