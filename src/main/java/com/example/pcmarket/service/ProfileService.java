package com.example.pcmarket.service;

import com.example.pcmarket.base.BaseService;
import com.example.pcmarket.entity.ProfileEntity;
import com.example.pcmarket.payload.ProfileDTO;

import java.util.Optional;

public interface ProfileService extends BaseService<ProfileDTO,ProfileEntity> {

    Optional<ProfileEntity> findByPhoneNumberAndVisibleTrue(String phone);
}
