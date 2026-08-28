package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.AdsListResponse;
import com.example.graduate_work.DTO.response.ExtendedAdResponse;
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

    @Operation(summary = "Создание объявления", operationId = "addAd")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(implementation = AdResponse.class)))
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AdResponse> createAd(
            @RequestPart("data") @Valid CreateOrUpdateAdDto data,
            @RequestPart(value = "image", required = false) MultipartFile image) throws IOException {

        AdResponse response = adService.createAd(data);

        if (image != null && !image.isEmpty()) {
            imageService.uploadAdImage(response.getPk().longValue(), image);
        }
        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Получение всех объявлений", operationId = "getAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping
    public ResponseEntity<AdsListResponse> getAllAds() {
        return ResponseEntity.ok(adService.getAllAds());
    }

    @Operation(summary = "Получение объявлений авторизованного пользователя", operationId = "getAdsMe")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdsListResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ME)
    public ResponseEntity<AdsListResponse> getMyAds() {
        return ResponseEntity.ok(adService.getMyAds());
    }

    @Operation(summary = "Получение информации об объявлении", operationId = "getAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = ExtendedAdResponse.class)))
    @GetMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<ExtendedAdResponse> getAd(@PathVariable Long id) {
        return ResponseEntity.ok(adService.getAdById(id));
    }

    @Operation(summary = "Обновление объявления", operationId = "updateAds")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdResponse.class)))
    @PatchMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<AdResponse> updateAd(@PathVariable Long id,
                                               @Valid @RequestBody CreateOrUpdateAdDto dto) {
        return ResponseEntity.ok(adService.updateAd(id, dto));
    }

    @Operation(summary = "Удаление объявления", operationId = "removeAd")
    @ApiResponse(responseCode = "204", description = "No Content")
    @DeleteMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<Void> deleteAd(@PathVariable Long id) {
        adService.deleteAd(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Обновление картинки объявления", operationId = "updateAdsImage")
    @ApiResponse(responseCode = "200", description = "OK")
    @PostMapping(value = ApiPath.PATH_ADS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAdImage(@PathVariable Long id,
                                              @RequestPart("image") MultipartFile image) throws IOException {
        imageService.uploadAdImage(id, image);
        return ResponseEntity.ok().build();
    }
}
