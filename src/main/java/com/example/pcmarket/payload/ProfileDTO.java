package com.example.pcmarket.payload;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Setter
@Getter
@RequiredArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDTO {
    private String id;
    @NotBlank(message = "Name required")
    @NonNull
    private String name;
    @NotBlank(message = "Phone number required")
    @NonNull
    private String phone;
    @NotBlank(message = "Password required")
    @NonNull
    private String password;
    @NotBlank(message = "Region Id required")
    @NonNull
    private String regionId;
    private String role;
}
