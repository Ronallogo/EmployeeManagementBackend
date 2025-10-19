package com.employee.manager.Document.Domain;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface DocumentService {

    String saveFile(MultipartFile file) ;
    Map<String , Object> getFile(String fileName) ;

}
