package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.AdRepository;
import com.example.graduate_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;

    @Transactional
    public Ad createAd(CreateOrUpdateAdDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = auth.getName();

        User author = userRepository.findByLogin(currentLogin)
                .orElseThrow(() -> new IllegalArgumentException("User not found in context"));

        Ad ad = new Ad();
        ad.setTitle(dto.getTitle());
        ad.setPrice(Double.valueOf(dto.getPrice()));
        ad.setDescription(dto.getDescription());
        ad.setAuthor(author);

        return adRepository.save(ad);
    }
}