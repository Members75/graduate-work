package com.example.graduate_work.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.UUID;
@Slf4j
@Service
@RequiredArgsConstructor
public class ImageService {

    private static final Path STORAGE_ROOT = Paths.get("./uploads").toAbsolutePath();

    static {
        try {
            Files.createDirectories(STORAGE_ROOT);
        } catch (IOException ignored) {}
    }

    public void uploadAdImage(Long adId, MultipartFile file) throws IOException {
        String ext = getExtension(file.getOriginalFilename());
        String fileName = "ad-" + adId + "-" + UUID.randomUUID().toString() + "." + ext;
        Path dest = STORAGE_ROOT.resolve(fileName);
        file.transferTo(dest);
    }

    public void uploadUserAvatar(MultipartFile file) throws IOException {
        String ext = getExtension(file.getOriginalFilename());
        String fileName = "avatar-" + UUID.randomUUID().toString() + "." + ext;
        Path dest = STORAGE_ROOT.resolve(fileName);
        file.transferTo(dest);
    }

    public byte[] getImageData(String id) {
        Path path = STORAGE_ROOT.resolve(id);
        if (Files.exists(path)) {
            try {
                return Files.readAllBytes(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public String getContentType(Path path) {
        try {
            return Files.probeContentType(path);
        } catch (IOException e) {
            log.warn("Failed to probe content type for path {}", path, e);
            return null;
        }
    }

    private String getExtension(String filename) {
        int i = filename.lastIndexOf('.');
        return (i > 0 && i < filename.length() - 1)
                ? filename.substring(i + 1).toLowerCase()
                : "bin";
    }
}