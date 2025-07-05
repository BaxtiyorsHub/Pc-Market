package com.example.pcmarket.service;

import com.example.pcmarket.entity.ProfileEntity;
import com.example.pcmarket.enums.StatusProfile;
import com.example.pcmarket.exp.AppBadException;
import com.example.pcmarket.mapper.ProfileMapper;
import com.example.pcmarket.payload.ProfileDTO;
import com.example.pcmarket.payload.RegistrationDTO;
import com.example.pcmarket.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final ProfileService profileService;
    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    public String registration(RegistrationDTO dto) {
        Optional<ProfileEntity> result =
                profileService.findByPhoneNumberAndVisibleTrue(dto.getPhone());
        if (result.isPresent()) {
            ProfileEntity profile = result.get();
            if (profile.getStatus().equals(StatusProfile.NOT_ACTIVE)) profileService.delete(profile.getId());
            else throw new AppBadException("User already exists");
        }

        profileService.create(new ProfileDTO(dto.getName(), dto.getPhone(), dto.getPassword(), dto.getRegionId()));

        return "Tasdiqlash kodi jo'natildi";
    }
}
