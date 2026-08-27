package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.AdsListResponse;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.AdService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Tag(name = "Объявления")
@RequestMapping(ApiPath.PATH_ADS)
public class AdController {

    private final AdService adService;

    public AdController(AdService adService) {
        this.adService = adService;
    }

    @Operation(summary = "Создание объявления с изображением", operationId = "createAdWithImage")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(type = "integer", format = "int32", example = "123")))
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Integer> createAdWithImage(
            @RequestPart("data") @Valid CreateOrUpdateAdDto data,
            @RequestPart(value = "image", required = false) MultipartFile image) {

        var ad = adService.createAd(data);

        // TODO: сохранить файл image и установить ad.setImageUrl(...)

        return ResponseEntity.status(201).body(ad.getId().intValue());
    }

    @Operation(summary = "Получение списка объявлений (публичный)", operationId = "listAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping
    public ResponseEntity<AdsListResponse> listAds() {
        // Для этапа III можно вернуть пустой список или сделать полноценную пагинацию позже.
        var response = new AdsListResponse();
        response.setCount(0);
        response.setItems(java.util.Collections.emptyList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение собственных объявлений пользователя", operationId = "listMyAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ME)
    public ResponseEntity<AdsListResponse> getMyAds() {
        // TODO: реализовать получение объявлений текущего пользователя через adService
        var response = new AdsListResponse();
        response.setCount(0);
        response.setItems(java.util.Collections.emptyList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Получение расширенных данных объявления", operationId = "getAdExtended")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = com.example.graduate_work.DTO.response.ExtendedAdResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<com.example.graduate_work.DTO.response.ExtendedAdResponse> getAd(
            @PathVariable Integer id) {

        var ad = adService.getAd(id.longValue());

        var response = new com.example.graduate_work.DTO.response.ExtendedAdResponse();
        response.setPk(ad.getId().intValue());
        response.setTitle(ad.getTitle());
        response.setPrice(ad.getPrice());
        response.setDescription(ad.getDescription());
        response.setAuthorId(ad.getAuthor().getId().intValue());
        response.setImageUrl(ad.getImageUrl());
        // другие поля ExtendedAdResponse

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Частичное обновление объявления", operationId = "patchAd")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdResponse.class)))
    @PatchMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<AdResponse> patchAd(
            @PathVariable Integer id,
            @Valid @RequestBody CreateOrUpdateAdDto dto) {

        var ad = adService.updateAd(id.longValue(), dto);

        var response = new AdResponse();
        response.setPk(ad.getId().intValue());
        response.setTitle(ad.getTitle());
        response.setPrice(ad.getPrice());
        response.setDescription(ad.getDescription());
        response.setAuthor(ad.getAuthor().getId().intValue());
        response.setImageUrl(ad.getImageUrl());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Загрузка изображения для объявления", operationId = "uploadAdImage")
    @ApiResponse(responseCode = "200", description = "OK")
    @PostMapping(value = ApiPath.PATH_ADS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAdImage(
            @PathVariable Integer id,
            @RequestPart("image") MultipartFile image) {

        // TODO: получить Ad, сохранить файл, обновить imageUrl

        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Удаление объявления", operationId = "deleteAd")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<Void> deleteAd(@PathVariable Integer id) {
        adService.deleteAd(id.longValue());
        return ResponseEntity.noContent().build();
    }
}