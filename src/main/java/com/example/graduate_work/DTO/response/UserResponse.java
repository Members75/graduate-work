package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.example.graduate_work.model.Role;

@Data
@Schema(description = "Информация о пользователе")
public class UserResponse {
    @Schema(name = "id", example = "1", type = "integer")
    private Integer id;

    @Schema(name = "firstName", example = "Иван")
    private String firstName;

    @Schema(name = "lastName", example = "Иванов")
    private String lastName;

    @Schema(name = "phone", example = "+79991234567")
    private String phone;

    @Schema(name = "role", example = "USER", allowableValues = {"USER", "ADMIN"})
    private Role role; // ✅ не Spring, а свой enum

    @Schema(name = "image", example = "/images/user1.jpg")
    private String image;
}