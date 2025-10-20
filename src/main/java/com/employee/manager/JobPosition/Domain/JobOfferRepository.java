package com.employee.manager.JobPosition.Domain;

import com.employee.manager.JobPosition.Api.JobOfferResponse;
import com.employee.manager.JobPosition.Domain.QueryResult.JobOfferData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;


@Repository
public interface JobOfferRepository extends JpaRepository<JobOffer , Long> {

//     "title": "Offre developpeur",
//             "job_name": "Developpeur",
//             "tracking_id": "a64afd6e-8907-4a86-8f39-a7523cae3436",
//             "job_tracking_id": "f1fd550c-2d88-415c-ae99-057c6a60313a",
//             "publication_date": "2025-10-19T01:47:00.817862",
//             "description": "Developpeur flutter"
@Query(value = """
        SELECT 
            jo.title AS title, 
            jp.title AS jobName, 
            jo.tracking_id AS trackingId, 
            jp.tracking_id AS jobTrackingId, 
            jo.date_created AS publicationDate, 
            jo.description AS description
        FROM job_offer jo
        JOIN job_position jp ON jp.id = jo.job_id
        ORDER BY jo.id DESC
        """, nativeQuery = true)
List<JobOfferData> findAllWithJobInfo();


    @Query(value = """
        SELECT 
            jo.title AS title, 
            jp.title AS jobName, 
            jo.tracking_id AS trackingId, 
            jp.tracking_id AS jobTrackingId, 
            jo.date_created AS publicationDate, 
            jo.description AS description
        FROM job_offer jo
        JOIN job_position jp ON jp.id = jo.job_id
        WHERE jp.tracking_id = :tracking_id
        ORDER BY jo.id DESC
        """, nativeQuery = true)
    List<JobOfferData> findAllWithJobInfoForOne(@Param("tracking_id") UUID tracking_id);



}
