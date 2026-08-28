package com.example.graduate_work.util;

import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Component
public class FileStorageUtil {

    private final Path storageRoot;

    @SneakyThrows
    public FileStorageUtil() {
        String path = System.getProperty("file.storage.path", "./uploads");
        this.storageRoot = Paths.get(path).toAbsolutePath();
        Files.createDirectories(storageRoot);
    }

    @SneakyThrows
    public String storeFile(MultipartFile file, String subFolder) {
        String originalName = file.getOriginalFilename();
        String extension = getExtension(originalName);
        String fileName = UUID.randomUUID().toString() + extension;

        Path folder = storageRoot.resolve(subFolder);
        Files.createDirectories(folder);

        Path targetPath = folder.resolve(fileName);
        file.transferTo(targetPath);

        return subFolder + "/" + fileName;
    }

    private String getExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) return ".bin";
        String ext = fileName.substring(fileName.lastIndexOf("."));
        return ext.toLowerCase();
    }

    @SneakyThrows
    public void deleteFile(String relativePath) {
        Path fullPath = storageRoot.resolve(relativePath);
        FileSystemUtils.deleteRecursively(fullPath);
    }
}