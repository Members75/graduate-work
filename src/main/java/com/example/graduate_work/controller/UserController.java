package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.NewPasswordDto;
import com.example.graduate_work.DTO.response.UserResponse;
import com.example.graduate_work.constant.ApiPath;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Пользователи")
@RequestMapping(ApiPath.PATH_USERS)
public class UserController {

    @Operation(summary = "Получение информации об авторизованном пользователе", operationId = "getUser")
    @ApiResponse(responseCode = "200", description = "OK", content = {@io.swagger.v3.oas.annotations.media.Content(schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = UserResponse.class))})
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @GetMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> getMe() {
        return ResponseEntity.ok(new UserResponse());
    }

    @Operation(summary = "Обновление информации об авторизованном пользователе", operationId = "updateUser")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PatchMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> updateMe(@Valid @RequestBody com.example.graduate_work.DTO.request.UpdateUserDto dto) {
        return ResponseEntity.ok(new UserResponse());
    }

    @Operation(summary = "Смена пароля пользователя", operationId = "changePassword")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PutMapping(ApiPath.PATH_USERS_SET_PASSWORD)
    public ResponseEntity<Void> changePassword(@Valid @RequestBody NewPasswordDto dto) {
        // TODO: бизнес-логика смены пароля
        return ResponseEntity.ok().build();
    }
}
