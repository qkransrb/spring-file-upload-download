package com.example.resource.controller;

import com.example.resource.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @GetMapping
    public ResponseEntity<Resource> downloadFile(@RequestParam String fileName) {
        Resource resource = fileService.loadAsResource(fileName);
        MediaType mediaType = fileService.getMediaType(fileName);
        return ResponseEntity.ok().contentType(mediaType).body(resource);
    }

    @PostMapping
    public ResponseEntity<String> fileUpload(@RequestPart MultipartFile file) {
        String message = fileService.saveToServer(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(message);
    }
}
