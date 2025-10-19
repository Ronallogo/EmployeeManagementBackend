package com.employee.manager.JobPosition.Domain.QueryResult;


import java.time.LocalDate;
import java.util.UUID;

//jo.title AS title,
//jp.title AS jobName,
//jo.tracking_id AS trackingId,
//jp.tracking_id AS jobTrackingId,
//jo.date_created AS publicationDate,
//jo.description AS description
public interface JobOfferData {

    String getTitle() ;
    String getJobName();
    UUID getTrackingId();
    UUID getJobTrackingId();
    String getDescription();
    LocalDate getPublicationDate();


}
