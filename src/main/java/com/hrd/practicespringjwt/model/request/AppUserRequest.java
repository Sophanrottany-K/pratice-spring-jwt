package com.hrd.practicespringjwt.model.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppUserRequest {
    @NotNull(message = "Name can not be blank")
    @Schema(defaultValue = "kimi")
    private String fullName;

    @Email(message = "Invalid email input")
    @Schema(defaultValue = "kimi@gmail.com")
    private String email;
    @Schema(defaultValue = "123")
    private String password;

}
