package com.employee.manager.User.Domain;


import com.employee.manager.User.UserEvents.EmployeeSendEntityEvent;
import com.employee.manager.User.UserEvents.EmployeeSendEntityProvided;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class UserListeners implements  EmployeeListeners {


    private final EmployeeRepository repo ;

    public UserListeners(EmployeeRepository repo) {
        this.repo = repo;
    }


    @Override
    public void sendEmployeeEntity(EmployeeSendEntityEvent event) {

        var result = this.repo.findByTrackingId(event.employee_tracking_id())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.OK , "employee not found"));

        event.future().complete(new EmployeeSendEntityProvided(
                result.getId() ,
                result.getTracking_id() ,
                result.getName() ,
                result.getSurname(),
                result.getEmail(),
                result.getAddress() ,
                result.getPhoto() ,
                result.getPhone(),
                result.getBirthday(),
                null
        ));

    }
}
