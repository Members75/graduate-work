package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.NewPasswordDto;
import com.example.graduate_work.exception.BadRequestException;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void changePassword(NewPasswordDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = auth.getName();

        User user = userRepository.findByLogin(currentLogin)
                .orElseThrow(() -> new com.example.graduate_work.exception.ResourceNotFoundException("User not found"));

        // Проверка старого пароля
        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Old password is incorrect");
        }

        user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);
    }
}