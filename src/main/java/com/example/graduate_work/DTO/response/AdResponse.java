package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Ответ по объявлению")
public class AdResponse {
    @Schema(name = "pk", example = "123")
    private Long pk;  // было Integer — исправлено на Long

    @Schema(name = "title", example = "Продам велосипед")
    private String title;

    @Schema(name = "price", example = "15000")
    private Integer price;

    @Schema(name = "description", example = "Велосипед в хорошем состоянии")
    private String description;

    @Schema(name = "authorId", example = "42")
    private Long authorId;  // тоже Long для согласованности

    @Schema(name = "imagePath", example = "ads/abc-123.jpg")
    private String imagePath;
}