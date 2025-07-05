package com.example.pcmarket.payload;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@RequiredArgsConstructor
public class ProfileDTO {
    @NonNull
    private String name;
    @NonNull
    private String phone;
    @NonNull
    private String password;
    @NonNull
    private String regionId;
    private String role;
}
