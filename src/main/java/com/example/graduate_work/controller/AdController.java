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
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Объявления")
@RequestMapping(ApiPath.PATH_ADS)
public class AdController {

    @Operation(summary = "Создание объявления", operationId = "createAd")
    @ApiResponse(responseCode = "201", description = "Created",
            content = @Content(schema = @Schema(type = "integer", format = "int32", example = "101")))
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @PostMapping
    public ResponseEntity<Integer> createAd(@Valid @RequestBody CreateOrUpdateAdDto dto) {
        return ResponseEntity.status(201).body(101);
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

    @Operation(summary = "Получение расширенных данных объявления", operationId = "getAdExtended")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = ExtendedAdResponse.class)))
    @ApiResponse(responseCode = "404", description = "Not Found")
    @GetMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<ExtendedAdResponse> getAd(@PathVariable Integer id) {
        return ResponseEntity.ok(new ExtendedAdResponse());
    }

    @Operation(summary = "Обновление объявления", operationId = "updateAd")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = AdResponse.class)))
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @ApiResponse(responseCode = "404", description = "Not Found")
    @PutMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<AdResponse> updateAd(@PathVariable Integer id,
                                               @Valid @RequestBody CreateOrUpdateAdDto dto) {
        var response = new AdResponse();
        response.setPk(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Удаление объявления", operationId = "deleteAd")
    @ApiResponse(responseCode = "204", description = "No Content")
    @ApiResponse(responseCode = "404", description = "Not Found")
    @DeleteMapping(ApiPath.PATH_ADS_ID)
    public ResponseEntity<Void> deleteAd(@PathVariable Integer id) {
        return ResponseEntity.noContent().build();
    }
}
