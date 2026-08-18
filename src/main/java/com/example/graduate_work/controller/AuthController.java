package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.LoginDto;
import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.constant.ApiPath;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Авторизация")
@RequestMapping("")
public class AuthController {

    @Operation(summary = "Регистрация пользователя", operationId = "register")
    @ApiResponse(responseCode = "201", description = "Created")
    @ApiResponse(responseCode = "400", description = "Bad Request")
    @PostMapping(ApiPath.PATH_REGISTER)
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterDto dto) {
        return ResponseEntity.status(201).build();
    }

    @Operation(summary = "Авторизация пользователя", operationId = "login")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping(ApiPath.PATH_LOGIN)
    public ResponseEntity<?> login(@Valid @RequestBody LoginDto dto) {
        return ResponseEntity.ok().build();
    }
}
