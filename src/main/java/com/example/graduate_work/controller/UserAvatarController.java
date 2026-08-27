package com.example.graduate_work.controller;

import com.example.graduate_work.service.ImageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/users/me")
@Tag(name = "Профиль пользователя")
@RequiredArgsConstructor
public class UserAvatarController {

    private final ImageService imageService;

    @Operation(summary = "Загрузить аватар пользователя", operationId = "uploadUserAvatar")
    @PostMapping("/avatar")
    public ResponseEntity<Void> uploadAvatar(@RequestPart("avatar") MultipartFile avatar) throws IOException {
        imageService.uploadUserAvatar(avatar);
        return ResponseEntity.noContent().build();
    }
}