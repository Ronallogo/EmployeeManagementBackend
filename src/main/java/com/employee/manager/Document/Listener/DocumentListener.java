package com.employee.manager.Document.Listener;


import com.employee.manager.Document.Domain.Document;
import com.employee.manager.Document.Domain.DocumentRepository;
import com.employee.manager.Document.Event.DocumentSaveEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class DocumentListener {

    private final DocumentRepository repo ;

    public DocumentListener(DocumentRepository repo) {
        this.repo = repo;
    }

    @EventListener
    public  void documentSaveListener(DocumentSaveEvent event){


        this.repo.save(
                new Document(
                        UUID.randomUUID() ,
                        event.tracking_id_owner() ,
                        event.description() ,
                        event.path() ,
                        event.title(),
                        event.type())
        ) ;
    }
}
