package com.employee.manager.Document.Event;

import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public record DocumentSaveEvent(
        String title ,
        String path ,
        String type ,
        String description ,
        UUID tracking_id_owner

) {
}
