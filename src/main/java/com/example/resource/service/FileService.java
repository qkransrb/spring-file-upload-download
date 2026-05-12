package com.example.resource.service;

import com.example.resource.Constants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileService {

    public Resource loadAsResource(String fileName) {
        try {
            Path file = Constants.STORAGE_ADDRESS_PATH.resolve(fileName);
            UrlResource resource = new UrlResource(file.toUri());

            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new IllegalArgumentException("Resource not found: " + fileName);
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String saveToServer(MultipartFile file) {
        try {
            if (file.isEmpty()) {
                throw new IllegalArgumentException("File is empty");
            }

            Path destinationFile = Constants.STORAGE_ADDRESS_PATH.resolve(
                    Paths.get(Objects.requireNonNull(file.getOriginalFilename()))
            );

            if (!destinationFile.getParent().equals(Constants.STORAGE_ADDRESS_PATH.toAbsolutePath())) {
                throw new IllegalArgumentException();
            }

            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, destinationFile, StandardCopyOption.REPLACE_EXISTING);
            }

            return "File uploaded successfully";
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public MediaType getMediaType(String fileName) {
        try {
            return MediaType.parseMediaType(
                    Files.probeContentType(
                            Paths.get("file:" + Constants.STORAGE_ADDRESS + fileName)
                    )
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
