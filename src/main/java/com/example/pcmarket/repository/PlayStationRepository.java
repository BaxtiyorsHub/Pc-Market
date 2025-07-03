package com.example.pcmarket.repository;

import com.example.pcmarket.entity.PlayStationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayStationRepository extends JpaRepository<PlayStationEntity, String> {
}
