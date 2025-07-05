package com.example.pcmarket.repository;

import com.example.pcmarket.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<ProfileEntity,String> {

    /** Find Profile by phone number
     * @param phoneNumber -> profile phone number
     * @return ProfileEntity
     */
    @Query("SELECT p FROM ProfileEntity p WHERE p.phone = ?1 AND p.visible = true")
    Optional<ProfileEntity> findByPhoneNumberAndVisibleTrue(String phoneNumber);
}
