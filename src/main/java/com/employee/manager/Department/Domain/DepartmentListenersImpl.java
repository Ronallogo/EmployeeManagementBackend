package com.employee.manager.Department.Domain;


import com.employee.manager.Department.DepartmentEvents.DepartmentSenEntityProvider;
import com.employee.manager.Department.DepartmentEvents.DepartmentSendEntityEvent;
import com.employee.manager.Department.DepartmentEvents.DepartmentSetChiefEvent;
import com.employee.manager.User.UserEvents.UserDeletionEvent;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class DepartmentListenersImpl  implements DepartmentListeners{

    private final DepartmentRepository repo ;

    public DepartmentListenersImpl(DepartmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public void DepartmentSendEntityListener(DepartmentSendEntityEvent event) {
        var result = this.repo.findByTrackingId(event.tracking_id())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "department not found"));


        event.provider().complete(new DepartmentSenEntityProvider(
                result.getId() ,
                result.getTitle() ,
                result.getDescription() ,
                result.getTracking_id()
        )) ;
    }

    @Override
    public void DepartSetChiefListener(DepartmentSetChiefEvent event) {
        var department = this.repo.findByTrackingId(event.department_id())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND , "department not found"));


    }

    @Override
    public void chiefDrop(UserDeletionEvent event) {

    }
}
