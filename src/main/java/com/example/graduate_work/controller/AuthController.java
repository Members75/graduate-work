package com.example.graduate_work.controller;

import com.example.graduate_work.DTO.request.LoginDto;
import com.example.graduate_work.DTO.request.NewPasswordDto;
import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.constant.ApiPath;
import com.example.graduate_work.service.AuthService;
import com.example.graduate_work.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Авторизация")
@RequestMapping("")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @Operation(summary = "Регистрация пользователя", operationId = "register")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping(ApiPath.PATH_REGISTER)
    public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterDto dto) {
        UserDto result = userService.register(dto);
        return ResponseEntity.status(201).body(result);
    }

    @Operation(summary = "Авторизация пользователя", operationId = "login")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping(ApiPath.PATH_LOGIN)
    public ResponseEntity<Void> login(@Valid @RequestBody LoginDto dto) {
        authService.login(dto);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Смена пароля", operationId = "setPassword")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @PostMapping(ApiPath.PATH_USERS_SET_PASSWORD)
    public ResponseEntity<Void> changePassword(@Valid @RequestBody NewPasswordDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        userService.changePassword(auth.getName(), dto);
        return ResponseEntity.ok().build();
    }
}