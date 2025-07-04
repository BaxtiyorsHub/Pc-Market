package com.example.pcmarket.config;

import com.example.pcmarket.enums.ProfileRole;
import com.example.pcmarket.enums.StatusProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class CustomUserDetail implements UserDetails {

    private final String profileId;
    private final String username;
    private final String password;
    private final StatusProfile status;
    private final ProfileRole role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // foydalanuvchi muddatsiz
    }

    @Override
    public boolean isAccountNonLocked() {
        return status.equals(StatusProfile.ACTIVE);
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // parol muddatsiz
    }

    @Override
    public boolean isEnabled() {
        return status.equals(StatusProfile.ACTIVE);
    }
}
