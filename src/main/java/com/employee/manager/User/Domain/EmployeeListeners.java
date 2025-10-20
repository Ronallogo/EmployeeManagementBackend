package com.employee.manager.User.Domain;

import com.employee.manager.User.UserEvents.EmployeeSendEntityEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;


public interface EmployeeListeners {


    @EventListener
    void sendEmployeeEntity(EmployeeSendEntityEvent event);

}
