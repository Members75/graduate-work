package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Обновление пароля")
public class NewPasswordDto {
    @Size(min = 8, max = 16)
    @Schema(name = "currentPassword", example = "oldSecret123")
    private String currentPassword;

    @Size(min = 8, max = 16)
    @Schema(name = "newPassword", example = "newSecret123")
    private String newPassword;
}