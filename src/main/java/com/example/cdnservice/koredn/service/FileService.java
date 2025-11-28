package com.example.cdnservice.koredn.service;

import com.example.cdnservice.koredn.cache.LruCache;
import com.example.cdnservice.koredn.model.FileMeta;
import com.example.cdnservice.koredn.repository.FileMetaRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.file.*;
import java.time.Instant;

@Service
public class FileService {

    private static final Logger log = LoggerFactory.getLogger(FileService.class);


    private final FileMetaRepository repo;

    @Value("${cdn.storage.path}")
    private String storagePath;

    public FileService(FileMetaRepository repo) {
        this.repo = repo;
    }

    public FileMeta upload(MultipartFile file) throws Exception {
        Path folder = Paths.get(storagePath);

        if (!Files.exists(folder)) Files.createDirectories(folder);

        Path filePath = folder.resolve(file.getOriginalFilename());
        Files.write(filePath, file.getBytes());

        FileMeta meta = new FileMeta(
                null,
                file.getOriginalFilename(),
                file.getSize(),
                String.valueOf(file.hashCode()),
                Instant.now()
        );

        return repo.save(meta);
    }
    private final LruCache<Long, byte[]> cache = new LruCache<>(20);

    public byte[] getFile(Long id) throws Exception {

        if (cache.contains(id)) {
            log.info("Cache HIT for file ID{}", id);
            return cache.get(id);
        }
        log.info("Cache MISS for file ID {}", id);
        FileMeta meta = repo.findById(id).orElseThrow();
        Path filePath = Paths.get(storagePath).resolve(meta.getFilename());


        byte[] data = Files.readAllBytes(filePath);
        cache.put(id, data);
        return data;
    }


}