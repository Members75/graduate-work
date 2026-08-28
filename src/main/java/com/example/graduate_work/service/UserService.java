package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.NewPasswordDto;
import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.request.UpdateUserDto;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.DTO.response.UserResponse;
import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.mapper.DtoMapper;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final DtoMapper dtoMapper;

    @Transactional
    public UserDto register(RegisterDto dto) {
        if (userRepository.findByLogin(dto.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Логин уже занят");
        }
        User user = dtoMapper.toUserFromRegisterDto(dto);
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        User saved = userRepository.save(user);
        return dtoMapper.toUserDto(saved);
    }

    public UserResponse getProfile(String login) {
        User user = findUserOrThrow(login);
        return dtoMapper.toUserResponse(user);
    }

    @Transactional
    public UserResponse updateProfile(String login, UpdateUserDto dto) {
        User user = findUserOrThrow(login);
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setPhone(dto.getPhone());
        userRepository.save(user);
        return dtoMapper.toUserResponse(user);
    }

    @Transactional
    public void changePassword(String login, NewPasswordDto dto) {
        User user = findUserOrThrow(login);
        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Текущий пароль неверен");
        }
        user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);
    }

    private User findUserOrThrow(String login) {
        return userRepository.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден"));
    }
}