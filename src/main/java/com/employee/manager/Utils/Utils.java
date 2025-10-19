package com.employee.manager.Utils;


import com.employee.manager.Document.Domain.DocumentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

@Service
public class Utils {

    private final Path storagePath = Paths.get("uploads");



    public   Utils() throws IOException {


        if (!Files.exists(storagePath)) {
            Files.createDirectories(storagePath);
            System.out.println("📁 Dossier 'uploads' créé !");
        }
    }

    public String saveFile(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        assert fileName != null;
        Path destination = storagePath.resolve(fileName);

        // Sauvegarde le fichier sur le serveur
        Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        // Retourne le chemin du fichier (pour l'enregistrer dans la base)
        return destination.toString();
    }

    public Map<String , Object> getFile(String fileName) throws IOException {

        Path filePath = Paths.get("uploads").resolve(fileName);
        byte[] fileBytes = Files.readAllBytes(filePath);

        String contentType = Files.probeContentType(filePath);

        Map<String , Object> result = new HashMap<>() ;
        result.put("file" , fileBytes) ;
        result.put("contentType" , contentType) ;
        result.put("fileName" , fileBytes);
        return  result ;
    }

}
