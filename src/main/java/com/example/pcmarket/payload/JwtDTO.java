package com.example.pcmarket.payload;

import com.example.pcmarket.enums.ProfileRole;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class JwtDTO {
    private String username;
    private String code;
    private ProfileRole role;
}
