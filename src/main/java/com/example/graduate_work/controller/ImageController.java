package com.example.graduate_work.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/images")
public class ImageController {

    private final Path storageRoot;

    public ImageController() {
        String path = System.getProperty("file.storage.path", "./uploads");
        this.storageRoot = Paths.get(path).toAbsolutePath();
    }

    @GetMapping(value = "/{path}", produces = {"image/png", "image/jpeg", "image/gif", "image/*"})
    public ResponseEntity<FileSystemResource> getImage(@PathVariable String path) {
        try {
            Path fullPath = storageRoot.resolve(path);

            if (!Files.exists(fullPath) || !Files.isRegularFile(fullPath)) {
                return ResponseEntity.notFound().build();
            }

            var resource = new FileSystemResource(fullPath);
            String contentType = Files.probeContentType(fullPath);

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType != null ? contentType : "application/octet-stream"))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fullPath.getFileName().toString() + "\"")
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}