package com.example.pcmarket.repository;

import com.example.pcmarket.entity.CaseForPcEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeripheralRepository extends JpaRepository<CaseForPcEntity, String> {
}
