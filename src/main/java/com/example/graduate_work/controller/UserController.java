package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.NewPasswordDto;
import com.example.graduate_work.DTO.request.UpdateUserDto;
import com.example.graduate_work.DTO.response.UserResponse;
import com.example.graduate_work.constant.ApiPath;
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
@Tag(name = "Пользователи")
@RequestMapping(ApiPath.PATH_USERS)
public class UserController {

    @Operation(summary = "Получение информации об авторизованном пользователе", operationId = "getUser")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @GetMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> getMe() {
        return ResponseEntity.ok(new UserResponse());
    }

    @Operation(summary = "Обновление информации пользователя", operationId = "updateUser")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @PatchMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> updateMe(@Valid @RequestBody UpdateUserDto dto) {
        return ResponseEntity.ok(new UserResponse());
    }

    @Operation(summary = "Загрузка аватара пользователя", operationId = "uploadUserAvatar")
    @ApiResponse(responseCode = "200", description = "OK")
    @PostMapping(value = ApiPath.PATH_USERS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadUserAvatar(@RequestPart("image") MultipartFile image) {
        // TODO: сохранить файл и обновить User.image
        return ResponseEntity.ok().build();
    }
}