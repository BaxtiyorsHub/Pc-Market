package com.example.pcmarket.config;

import com.example.pcmarket.entity.ProfileEntity;
import com.example.pcmarket.exp.AppBadException;
import com.example.pcmarket.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final ProfileRepository profileRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<ProfileEntity> fromDb = profileRepository.findByIdAndVisibleTrue(username);
        if (fromDb.isEmpty()) throw new AppBadException("User not found");

        ProfileEntity profile = fromDb.get();
        return new CustomUserDetail(
                profile.getId(),
                profile.getPhoneNumber(),
                profile.getPassword(),
                profile.getStatus(),
                profile.getRole());
    }
}
