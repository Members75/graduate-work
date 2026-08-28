package com.example.graduate_work.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Создание/обновление объявления")
public class CreateOrUpdateAdDto {
    @Size(min = 4, max = 32)
    @Schema(name = "title", example = "Продам велосипед")
    private String title;

    @Min(0) @Max(10_000_000)
    @Schema(name = "price", example = "15000")
    private Integer price;

    @Size(min = 8, max = 64)
    @Schema(name = "description", example = "Велосипед в хорошем состоянии")
    private String description;
}
