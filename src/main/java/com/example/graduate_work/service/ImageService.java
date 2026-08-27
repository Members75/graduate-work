package com.example.graduate_work.service;

import com.example.graduate_work.exception.AccessDeniedException;
import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.AdRepository;
import com.example.graduate_work.repository.UserRepository;
import com.example.graduate_work.util.FileStorageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final FileStorageUtil fileStorageUtil;

    @Transactional
    public void uploadAdImage(Long adId, MultipartFile image) throws IOException {
        Ad ad = adRepository.findById(adId)
                .orElseThrow(() -> new ResourceNotFoundException("Ad not found"));

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = auth.getName();

        User author = ad.getAuthor();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!author.getLogin().equals(currentLogin) && !isAdmin) {
            throw new AccessDeniedException("You can't upload image for this ad");
        }

        String path = fileStorageUtil.storeFile(image, "ads");
        ad.setImagePath(path);
        adRepository.save(ad);
    }

    @Transactional
    public void uploadUserAvatar(MultipartFile image) throws IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentLogin = auth.getName();

        User user = userRepository.findByLogin(currentLogin)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String path = fileStorageUtil.storeFile(image, "avatars");
        user.setAvatarPath(path);
        userRepository.save(user);
    }
}