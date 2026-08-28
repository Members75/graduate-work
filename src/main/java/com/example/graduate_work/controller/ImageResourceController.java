package com.example.graduate_work.controller;

import com.example.graduate_work.service.ImageService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;

@RestController
@RequestMapping("/images")
@Tag(name = "Картинки")
public class ImageResourceController {

    private final ImageService imageService;

    public ImageResourceController(ImageService imageService) {
        this.imageService = imageService;
    }

    @GetMapping(value = "/{id}", produces = {"image/png", "image/jpeg", "image/gif", "image/*"})
    public ResponseEntity<byte[]> getImageById(@PathVariable String id) {
        byte[] data = imageService.getImageData(id); // этот метод должен быть в ImageService
        if (data == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(imageService.getContentType(Path.of(id))))
                .body(data);
    }
}
