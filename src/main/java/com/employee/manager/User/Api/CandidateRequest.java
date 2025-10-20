package com.employee.manager.User.Api;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public record CandidateRequest(
        String name ,

        String surname ,

        String address ,

        String password ,

        String phone ,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        LocalDate birthday ,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "UTC")
        LocalDate  date_apply ,

        String email ,
        InfoFile infoFileCv ,
        InfoFile infoFilePhoto


) {
}
