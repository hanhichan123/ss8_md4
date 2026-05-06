package com.ra.controller;

import com.ra.service.UploadSevice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files/upload")
@RequiredArgsConstructor
public class UploadFileController {
    private final UploadSevice  uploadSevice;
    @PostMapping
    public ResponseEntity<?> upload(@ModelAttribute("file") MultipartFile file) {
        String url = uploadSevice.update(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(url);

    }
}
