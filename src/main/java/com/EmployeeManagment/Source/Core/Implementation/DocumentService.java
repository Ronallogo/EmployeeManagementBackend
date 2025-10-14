package com.EmployeeManagment.Source.Core.Implementation;

import com.EmployeeManagment.Source.Content.Repository.DocumentRepository;
import com.EmployeeManagment.Source.Models.Message;
import com.EmployeeManagment.Source.Models.Document;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
@Transactional
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository ;


    public void saveDocument(String extension ,  MultipartFile file , Message ms  ) throws IOException {
        this.documentRepository.save(Document.builder()
                        .extension(extension)

                        .content(file != null ? file.getBytes() : null)
                        .message(ms)
                .build());
    }

    public Optional<Document> getDocument(Long id){
        return this.documentRepository.findById(id);
    }

    public void deleteDocument(Long id){
        this.documentRepository.deleteById(id);
    }

    public Optional<Document> getByMessageId(Long id_ms){
        return this.documentRepository.findByMessage(id_ms);
    }


}
