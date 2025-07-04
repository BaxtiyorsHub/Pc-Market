package com.example.pcmarket.repository;

import com.example.pcmarket.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<ProfileEntity,String> {

    /** Find Profile by profile id
     * @param id -> profile id
     * @return ProfileEntity
     */
    Optional<ProfileEntity> findByIdAndVisibleTrue(String id);
}
