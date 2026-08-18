package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.context.annotation.Role;

@Data
@Schema(description = "Информация о пользователе")
public class UserResponse {
    @Schema(name = "id", example = "1", type = "integer", format = "int32")
    private Integer id;

    @Schema(name = "email", example = "user@example.com")
    private String email;

    @Schema(name = "firstName", example = "Иван")
    private String firstName;

    @Schema(name = "lastName", example = "Иванов")
    private String lastName;

    @Schema(name = "phone", example = "+79991234567")
    private String phone;

    @Schema(name = "role", example = "USER", allowableValues = {"USER", "ADMIN"})
    private Role role;

    @Schema(name = "image", example = "/images/user1.jpg")
    private String image;
}