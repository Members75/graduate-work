package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Данные пользователя (профиль)")
public class UserResponse {
    @Schema(name = "id", example = "42")
    private Long id;

    @Schema(name = "login", example = "user123")
    private String login;

    @Schema(name = "firstName", example = "Иван")
    private String firstName;

    @Schema(name = "lastName", example = "Иванов")
    private String lastName;

    @Schema(name = "phone", example = "+79991234567")
    private String phone;

    @Schema(name = "role", example = "USER")
    private String role;

    @Schema(name = "avatarPath", example = "avatars/xyz-789.png")
    private String avatarPath;
}