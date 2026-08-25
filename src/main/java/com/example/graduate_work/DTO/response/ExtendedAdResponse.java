package com.example.graduate_work.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Расширенная информация об объявлении")
public class ExtendedAdResponse {
    @Schema(name = "pk", example = "101", type = "integer", format = "int32")
    private Integer pk;

    @Schema(name = "authorFirstName", example = "Иван")
    private String authorFirstName;

    @Schema(name = "authorLastName", example = "Иванов")
    private String authorLastName;

    @Schema(name = "description", example = "Велосипед в отличном состоянии")
    private String description;

    @Schema(name = "email", example = "user@example.com")
    private String email;

    @Schema(name = "image", example = "/images/ad1.jpg")
    private String image;

    @Schema(name = "phone", example = "+79991234567")
    private String phone;

    @Schema(name = "price", example = "15000", type = "integer", format = "int32")
    private Integer price;

    @Schema(name = "title", example = "Продам велосипед")
    private String title;
}
