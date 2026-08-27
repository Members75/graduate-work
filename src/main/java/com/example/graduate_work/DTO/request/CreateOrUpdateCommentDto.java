package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Комментарий к объявлению")
public class CreateOrUpdateCommentDto {
    @Size(min = 8, max = 64, message = "Текст комментария должен быть от 8 до 64 символов")
    @Schema(name = "text", example = "Хороший товар, всё соответствует описанию", required = true)
    private String text;
}