package com.example.graduate_work.DTO.request;

import com.example.graduate_work.model.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import com.example.graduate_work.model.Role;

@Data
@Schema(description = "Данные для регистрации пользователя")
public class RegisterDto {
    @Size(min = 4, max = 32)
    @Schema(name = "login", example = "user123")
    private String login;

    @Size(min = 8, max = 16)
    @Schema(name = "password", example = "secret123")
    private String password;

    @Size(min = 2, max = 16)
    @Schema(name = "firstName", example = "Иван")
    private String firstName;

    @Size(min = 2, max = 16)
    @Schema(name = "lastName", example = "Иванов")
    private String lastName;

    @Pattern(regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}")
    @Schema(name = "phone", example = "+79991234567")
    private String phone;

    @Schema(name = "role", example = "USER", allowableValues = {"USER", "ADMIN"})
    private Role role;
}

