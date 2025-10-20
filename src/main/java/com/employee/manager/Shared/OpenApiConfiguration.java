package com.employee.manager.Shared;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public GroupedOpenApi Employee(){
        return GroupedOpenApi.builder()
                .displayName("Employee")
                .group("albums")
                .packagesToScan("com.employee.manager.User.Api")
                .pathsToMatch("/api/v/employee/**")
                .build();
    }

    @Bean  GroupedOpenApi Skill(){
        return  GroupedOpenApi.builder()
                .displayName("Skill")
                .group("skill")
                .packagesToScan("com.employee.manager.Skill.Api")
                .pathsToMatch("/api/v/skill/**")
                .build();
    }

    @Bean
    public GroupedOpenApi JobPosition(){
        return GroupedOpenApi.builder()
                .displayName("Job")
                .group("job")
                .packagesToScan("com.employee.manager.JobPosition.Api")
                .pathsToMatch("/api/v/job/**")
                .build();
    }

    @Bean
    public GroupedOpenApi Candidate(){
        return GroupedOpenApi.builder()
                .displayName("Candidate")
                .group("candidate")
                .packagesToScan("com.employee.manager.User.Api")
                .pathsToMatch("/api/v/candidate/**")
                .build();
    }

    @Bean
    public GroupedOpenApi  Department(){
        return GroupedOpenApi.builder()
                .displayName("Department")
                .group("department")
                .packagesToScan("com.employee.manager.Department.Api")
                .pathsToMatch("/api/v/department/**")
                .build();
    }




    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Mail API")
                        .version("1.0.0")
                        .description("Documentation d'envoie de mail")
                        .contact(new Contact()
                                .name("ron_allogo")
                                .email("ronallogo45@gmail.com")
                        )
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://www.apache.org/licenses/LICENSE-2.0.html"))
                );
    }
}
