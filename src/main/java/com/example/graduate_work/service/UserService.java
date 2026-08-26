package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.RegisterDto;
import com.example.graduate_work.DTO.request.UserDto;
import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.mapper.DtoMapper;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final DtoMapper dtoMapper;

    public UserDto register(RegisterDto dto) {
        if (userRepository.findByLogin(dto.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Login already exists");
        }

        String hashedPassword = passwordEncoder.encode(dto.getPassword());
        User user = dtoMapper.toUserFromRegisterDto(dto);
        user.setPasswordHash(hashedPassword);

        User savedUser = userRepository.save(user);
        return dtoMapper.toUserDto(savedUser);
    }

    public UserDto getByLogin(String login) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return dtoMapper.toUserDto(user);
    }
}