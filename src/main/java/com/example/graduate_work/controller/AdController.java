package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.AdsListResponse;
import com.example.graduate_work.DTO.response.ExtendedAdResponse;
import com.example.graduate_work.constant.ApiPath;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Tag(name = "Объявления")
@RequestMapping(ApiPath.ADS)
public class AdController {

    // ИСПРАВЛЕНО: multipart/form-data для загрузки изображения + данных объявления
    @Operation(summary = "Создание объявления с изображением", operationId = "createAdWithImage")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(type = "integer", format = "int32", example = "123")))
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Integer> createAdWithImage(
            @RequestPart("data") @Valid CreateOrUpdateAdDto data,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        // TODO: сохранить объявление и файл, вернуть реальный ID из БД
        Integer newId = 123; // ЗАМЕНИТЬ на реальное сохранение в БД
        return ResponseEntity.status(201).body(newId);
    }

    @Operation(summary = "Получение списка объявлений", operationId = "listAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping
    public ResponseEntity<AdsListResponse> listAds() {
        var response = new AdsListResponse();
        response.setCount(0);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение собственных объявлений пользователя", operationId = "listMyAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ME)
    public ResponseEntity<AdsListResponse> getMyAds() {
        // TODO: получить объявления по текущему пользователю
        var response = new AdsListResponse();
        response.setCount(0);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение расширенных данных объявления", operationId = "getAdExtended")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = ExtendedAdResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<ExtendedAdResponse> getAd(@PathVariable Integer id) {
        return ResponseEntity.ok(new ExtendedAdResponse());
    }

    @Operation(summary = "Частичное обновление объявления", operationId = "patchAd")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdResponse.class)))
    @PatchMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<AdResponse> patchAd(@PathVariable Integer id,
                                              @Valid @RequestBody CreateOrUpdateAdDto dto) {
        var response = new AdResponse();
        response.setPk(id);
        // TODO: применить частичное обновление
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Загрузка изображения для объявления", operationId = "uploadAdImage")
    @ApiResponse(responseCode = "200", description = "OK")
    @PostMapping(value = ApiPath.PATH_ADS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAdImage(@PathVariable Integer id,
                                              @RequestPart("image") MultipartFile image) {
        // TODO: сохранить файл и обновить запись Ad
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Удаление объявления", operationId = "deleteAd")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<Void> deleteAd(@PathVariable Integer id) {
        return ResponseEntity.noContent().build();
    }
}