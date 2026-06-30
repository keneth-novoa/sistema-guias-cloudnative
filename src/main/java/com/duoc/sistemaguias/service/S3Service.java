package com.duoc.sistemaguias.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class S3Service {
    private final S3Client s3Client;

    @Value("${aws.s3.bucket:bucket-guias-demo}")
    private String bucketName;

    @Value("${app.storage.mode:local}")
    private String storageMode;

    @Value("${app.storage.local-path:/tmp/sistema-guias-s3}")
    private String localPath;

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String subirArchivo(Long guiaId, MultipartFile file) throws IOException {
        String key = "guias/guia-" + guiaId + "-" + file.getOriginalFilename();

        if ("aws".equalsIgnoreCase(storageMode)) {
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .contentType(file.getContentType())
                    .build();
            s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));
            return key;
        }

        Path target = Path.of(localPath, key);
        Files.createDirectories(target.getParent());
        Files.write(target, file.getBytes());
        return key;
    }

    public byte[] descargarArchivo(String key) {
        if ("aws".equalsIgnoreCase(storageMode)) {
            GetObjectRequest request = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();
            return s3Client.getObjectAsBytes(request).asByteArray();
        }

        try {
            return Files.readAllBytes(Path.of(localPath, key));
        } catch (IOException e) {
            throw new RuntimeException("No se pudo descargar el archivo local: " + key, e);
        }
    }
}
