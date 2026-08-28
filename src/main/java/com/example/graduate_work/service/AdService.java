package com.example.graduate_work.service;

import com.example.graduate_work.DTO.request.CreateOrUpdateAdDto;
import com.example.graduate_work.DTO.response.AdResponse;
import com.example.graduate_work.DTO.response.AdsListResponse;
import com.example.graduate_work.DTO.response.ExtendedAdResponse;
import com.example.graduate_work.exception.AccessDeniedException;
import com.example.graduate_work.exception.ResourceNotFoundException;
import com.example.graduate_work.mapper.DtoMapper;
import com.example.graduate_work.model.Ad;
import com.example.graduate_work.model.User;
import com.example.graduate_work.repository.AdRepository;
import com.example.graduate_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdService {

    private final AdRepository adRepository;
    private final UserRepository userRepository;
    private final DtoMapper dtoMapper;

    @Transactional
    public AdResponse createAd(CreateOrUpdateAdDto dto) {
        User author = getCurrentUser();
        Ad ad = new Ad();
        ad.setTitle(dto.getTitle());
        ad.setPrice(dto.getPrice());
        ad.setDescription(dto.getDescription());
        ad.setAuthor(author);
        adRepository.save(ad);
        return dtoMapper.toAdResponse(ad);
    }

    public AdsListResponse getAllAds() {
        List<Ad> ads = adRepository.findAll();
        return toAdsListResponse(ads);
    }

    public AdsListResponse getMyAds() {
        User author = getCurrentUser();
        List<Ad> ads = adRepository.findByAuthorId(author.getId());
        return toAdsListResponse(ads);
    }

    public ExtendedAdResponse getAdById(Long id) {
        Ad ad = findAdOrThrow(id);
        return dtoMapper.toExtendedAdResponse(ad);
    }

    @Transactional
    public AdResponse updateAd(Long id, CreateOrUpdateAdDto dto) {
        Ad ad = findAdOrThrow(id);
        checkOwnerOrAdmin(ad.getAuthor());
        ad.setTitle(dto.getTitle());
        ad.setPrice(dto.getPrice());
        ad.setDescription(dto.getDescription());
        adRepository.save(ad);
        return dtoMapper.toAdResponse(ad);
    }

    @Transactional
    public void deleteAd(Long id) {
        Ad ad = findAdOrThrow(id);
        checkOwnerOrAdmin(ad.getAuthor());
        adRepository.delete(ad);
    }

    // ─── Вспомогательные методы ───

    private Ad findAdOrThrow(Long id) {
        return adRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Объявление с id=" + id + " не найдено"));
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return userRepository.findByLogin(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден"));
    }

    private void checkOwnerOrAdmin(User author) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!author.getLogin().equals(auth.getName()) && !isAdmin) {
            throw new AccessDeniedException("Доступ запрещён: вы не владелец");
        }
    }

    private AdsListResponse toAdsListResponse(List<Ad> ads) {
        AdsListResponse response = new AdsListResponse();
        response.setCount(ads.size());
        response.setResults(ads.stream().map(dtoMapper::toAdResponse).toList());
        return response;
    }
}