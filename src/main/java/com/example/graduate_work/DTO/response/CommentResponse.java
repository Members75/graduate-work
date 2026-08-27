package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.Instant;

@Data
@Schema(description = "Комментарий")
public class CommentResponse {
    @Schema(name = "author", example = "1", type = "integer", format = "int32")
    private Integer author;

    @Schema(name = "authorImage", example = "/images/author1.jpg")
    private String authorImage;

    @Schema(name = "authorFirstName", example = "Иван")
    private String authorFirstName;

    @Schema(name = "createdAt", example = "1718901234000", type = "integer", format = "int64")
    private Long createdAt = Instant.now().toEpochMilli();

    @Schema(name = "pk", example = "201", type = "integer", format = "int32")
    private Integer pk;

    @Schema(name = "text", example = "Отличный товар!")
    private String text;
}
