package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.UpdateUserDto;
import com.example.graduate_work.DTO.response.UserResponse;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.ImageService;
import com.example.graduate_work.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping(ApiPath.PATH_USERS)
@Tag(name = "Пользователи")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final ImageService imageService;

    @Operation(summary = "Получение информации об авторизованном пользователе", operationId = "getUser")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @GetMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> getMe() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(userService.getProfile(auth.getName()));
    }

    @Operation(summary = "Обновление данных авторизованного пользователя", operationId = "updateUser")
    @ApiResponse(responseCode = "200", description = "OK",
            content = @Content(schema = @Schema(implementation = UserResponse.class)))
    @PatchMapping(ApiPath.PATH_USERS_ME)
    public ResponseEntity<UserResponse> updateMe(@Valid @RequestBody UpdateUserDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(userService.updateProfile(auth.getName(), dto));
    }

    @Operation(summary = "Обновление аватара авторизованного пользователя", operationId = "updateUserImage")
    @ApiResponse(responseCode = "200", description = "OK")
    @PostMapping(value = ApiPath.PATH_USERS_IMAGE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> uploadAvatar(@RequestPart("image") MultipartFile image) throws IOException {
        imageService.uploadUserAvatar(image);
        return ResponseEntity.ok().build();
    }
}