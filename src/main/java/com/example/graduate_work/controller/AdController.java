package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.AdService;
import com.example.graduate_work.service.ImageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@Tag(name = "Объявления")
@RequestMapping(ApiPath.PATH_ADS)
@RequiredArgsConstructor
public class AdController {

    private final AdService adService;
    private final ImageService imageService;

    @Operation(summary = "Создание объявления с изображением", operationId = "createAdWithImage")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(type = "integer", format = "int64", example = "123")))
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Long> createAdWithImage(
            @RequestPart("data") @Valid CreateOrUpdateAdDto data,
            @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {

        var ad = adService.createAd(data);
        Long newId = ad.getId();

        if (image != null && !image.isEmpty()) {
            imageService.uploadAdImage(newId, image);
        }

        return ResponseEntity.status(201).body(newId);
    }

    @Operation(summary = "Получение списка объявлений", operationId = "listAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = com.example.graduate_work.DTO.response.AdsListResponse.class)))
    @GetMapping
    public ResponseEntity<com.example.graduate_work.DTO.response.AdsListResponse> listAds() {
        var response = new com.example.graduate_work.DTO.response.AdsListResponse();
        response.setCount(0);
        // TODO: здесь вернуть реальный список из AdService.findAll()
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение собственных объявлений пользователя", operationId = "listMyAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = com.example.graduate_work.DTO.response.AdsListResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ME)
    public ResponseEntity<com.example.graduate_work.DTO.response.AdsListResponse> getMyAds() {
        var response = new com.example.graduate_work.DTO.response.AdsListResponse();
        response.setCount(0);
        // TODO: вернуть список объявлений текущего пользователя из AdService.findByAuthor()
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение расширенных данных объявления", operationId = "getAdExtended")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = com.example.graduate_work.DTO.response.ExtendedAdResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<com.example.graduate_work.DTO.response.ExtendedAdResponse> getAd(@PathVariable Long id) {
        // TODO: получить Ad по ID и вернуть в DTO
        return ResponseEntity.ok(new com.example.graduate_work.DTO.response.ExtendedAdResponse());
    }

    @Operation(summary = "Частичное обновление объявления", operationId = "patchAd")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = com.example.graduate_work.DTO.response.AdResponse.class)))
    @PatchMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<com.example.graduate_work.DTO.response.AdResponse> patchAd(@PathVariable Long id,
                                                                                     @Valid @RequestBody CreateOrUpdateAdDto dto) {
        var response = new com.example.graduate_work.DTO.response.AdResponse();
        response.setPk(id);
        // TODO: реализовать частичное обновление через AdService
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Загрузка изображения для объявления", operationId = "uploadAdImage")
    @ApiResponse(responseCode = "204", description = "No Content")
    @PostMapping(value = ApiPath.PATH_ADS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAdImage(@PathVariable Long id,
                                              @RequestPart("image") MultipartFile image) throws IOException {
        imageService.uploadAdImage(id, image);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Удаление объявления", operationId = "deleteAd")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<Void> deleteAd(@PathVariable Long id) {
        // TODO: удалить через AdService
        return ResponseEntity.noContent().build();
    }
}