    package com.employee.manager.User.Api;


    import com.fasterxml.jackson.annotation.JsonFormat;

    import java.time.LocalDate;
    import java.util.UUID;

    public record CandidateResponse(
            UUID tracking_id,
            String name ,
            String surname ,
            String email ,
            String password ,
            String address ,
            String photo ,
            String phone ,
           @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
            LocalDate birthday ,

            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
            LocalDate  date_apply
    ) {
    }
