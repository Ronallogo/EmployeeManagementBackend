package com.employee.manager.Department.Domain;


import com.employee.manager.Department.DepartmentEvents.DepartmentSendEntityEvent;
import com.employee.manager.Department.DepartmentEvents.DepartmentSetChiefEvent;
import com.employee.manager.User.UserEvents.UserDeletionEvent;
import org.springframework.context.event.EventListener;

public interface DepartmentListeners {

    @EventListener
    void DepartmentSendEntityListener(DepartmentSendEntityEvent event);

    @EventListener
    void DepartSetChiefListener(DepartmentSetChiefEvent event) ;

    @EventListener
    void chiefDrop(UserDeletionEvent event) ;
}
