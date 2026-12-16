package com.saksak.portfolio.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface StorageService {

    String uploadImage(MultipartFile file, String folder)
            throws IOException;

    String getImageUrl(String key);

    void delete(String key);

}
