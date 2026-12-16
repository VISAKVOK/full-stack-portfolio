package com.saksak.portfolio.service.IMPL;

import com.saksak.portfolio.service.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class CloudflareR2ServiceImpl implements StorageService {

    final S3Client s3Client;

    @Value("${cloudflare.r2.bucket}")
    private String bucket;
    @Value("${cloudflare.r2.public-url}")
    private String publicUrl;


    @Override
    public String uploadImage(MultipartFile file, String folder) throws IOException {

        if (file.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Images is required!");
        }

        // file.getContentType is the build in method that cut of only the types of file.
        String contentType = file.getContentType();
        String extension;

        if ("image/jpeg".equals(contentType)){
            extension = ".jpg";
        }
        else if ("image/png".equals(contentType)) {
            extension = ".png";

        }
        else if ("image/webp".equals(contentType)) {
            extension = ".webp";
        }
        else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only the jpg and png are allow.");
        }

        String filename = UUID.randomUUID() + extension;
        String key = folder + "/" + filename;

        PutObjectRequest request = PutObjectRequest.builder()

                // which bucket
                .bucket(bucket)
                //	Specifies the object's storage path
                .key(key)
                // what types of images
                .contentType(contentType)
                // created the request object
                .build();

        //Sends the file to Cloudflare R2.
        s3Client.putObject(

                // request where it needs to go
                request,
                // actual images data
                RequestBody.fromBytes(file.getBytes())
        );

        return key;
    }

    @Override
    public String getImageUrl(String key) {

        if (key == null || key.isBlank()){

            return null;
        }

        return publicUrl + "/" + key;
    }

    @Override
    public void delete(String key) {

        if (key == null || key.isBlank()){

            return;
        }

        DeleteObjectRequest request = DeleteObjectRequest
                .builder().bucket(bucket).key(key).build();

        s3Client.deleteObject(request);

    }
}
