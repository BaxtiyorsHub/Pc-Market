package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.ProfileEntity;
import com.example.pcmarket.mapper.ProfileMapper;
import com.example.pcmarket.payload.ProfileDTO;
import com.example.pcmarket.repository.ProfileRepository;
import com.example.pcmarket.service.ProfileService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProfileServiceImpl
        extends BaseServiceImpl<ProfileRepository, ProfileMapper, ProfileDTO, ProfileEntity>
        implements ProfileService {
    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    public ProfileServiceImpl(ProfileRepository repository, ProfileMapper mapper, ProfileRepository profileRepository, ProfileMapper profileMapper) {
        super(repository, mapper);
        this.profileRepository = profileRepository;
        this.profileMapper = profileMapper;
    }

    @Override
    public Optional<ProfileEntity> findByPhoneNumberAndVisibleTrue(String phone) {
        return profileRepository.findByPhoneNumberAndVisibleTrue(phone).or(Optional::empty);
    }
}
