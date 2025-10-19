package com.employee.manager.Document.Domain;


import com.employee.manager.Shared.BaseEntity;
import com.employee.manager.Shared.FILE;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "document" ,
    indexes = {
            @Index(name="idx_document_tracking_id" , columnList = "tracking_id") ,
            @Index(name="idx_document_owner_tracking_id" , columnList = "owner_tracking_id") ,
            @Index(name="idx_document_title" , columnList = "title")
    }
)
public class Document extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Column(name="tracking_id" , nullable = false , updatable = false)
    private UUID tracking_id ;
    @Column(name="owner_tracking_id" , nullable = false)
    private UUID owner_tracking_id ;
    @Column(name="title" , nullable = false)
    private String title ;
    @Column(name="description")
    private String description ;
    @Enumerated(EnumType.STRING)
    private FILE type ;

    public Document(UUID uuid, UUID trackingId, String description, String path, String title, String type) {
        this.setDescription(description);
        this.setOwner_tracking_id(trackingId);
        this.setType(FILE.valueOf(type));
        this.setTitle(title);
        this.setTracking_id(uuid);
    }
}
