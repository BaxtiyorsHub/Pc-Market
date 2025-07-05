package com.example.pcmarket.payload;

import com.example.pcmarket.enums.ProfileRole;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JwtDTO {
    @NonNull
    private String phone;
    @NonNull
    private String code;
    private ProfileRole role;
}
