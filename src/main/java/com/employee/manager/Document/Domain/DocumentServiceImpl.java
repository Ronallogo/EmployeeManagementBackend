package com.employee.manager.Document.Domain;


import com.employee.manager.Document.Api.DocumentResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.modulith.ApplicationModule;


@Service
public class DocumentServiceImpl {
    private final Path storagePath = Paths.get("uploads");

    private final DocumentRepository repo ;

    public DocumentServiceImpl(DocumentRepository repo) throws IOException {
        this.repo = repo;

        if (!Files.exists(storagePath)) {
            Files.createDirectories(storagePath);
            System.out.println("📁 Dossier 'uploads' créé !");
        }
    }




}
