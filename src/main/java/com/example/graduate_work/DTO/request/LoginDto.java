package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Данные для входа пользователя")
public class LoginDto {
    @Size(min = 4, max = 32, message = "username должен быть от 4 до 32 символов")
    @Schema(name = "username", type = "string", example = "user123", required = true)
    private String username;

    @Size(min = 8, max = 16, message = "password должен быть от 8 до 16 символов")
    @Schema(name = "password", type = "string", example = "secret123", required = true)
    private String password;
}