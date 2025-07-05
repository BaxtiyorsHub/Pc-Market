package com.example.pcmarket.payload;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationDTO {
    private String name;
    private String phone;
    private String password;
    private String confirmPassword;
    private String regionId;
}
