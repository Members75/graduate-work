package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Объявление (базовая версия)")
public class AdResponse {
    @Schema(name = "author", example = "1", type = "integer", format = "int32")
    private Integer author;

    @Schema(name = "image", example = "/images/ad1.jpg")
    private String image;

    @Schema(name = "pk", example = "101", type = "integer", format = "int32")
    private Integer pk;

    @Schema(name = "price", example = "15000", type = "integer", format = "int32")
    private Integer price;

    @Schema(name = "title", example = "Продам велосипед")
    private String title;
}