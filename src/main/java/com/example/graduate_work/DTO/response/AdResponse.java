package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Schema(description = "Ответ по объявлению")
public class AdResponse {
    @Schema(name = "pk", example = "123")
    private Integer pk;

    @Schema(name = "title", example = "Продам велосипед")
    private String title;

    @Schema(name = "price", example = "15000")
    private Integer price;

    @Schema(name = "description", example = "Велосипед в хорошем состоянии")
    private String description;

    @Schema(name = "authorId", example = "42")
    private Integer authorId;

    @Schema(name = "imagePath", example = "ads/abc-123.jpg")
    private String imagePath;
}