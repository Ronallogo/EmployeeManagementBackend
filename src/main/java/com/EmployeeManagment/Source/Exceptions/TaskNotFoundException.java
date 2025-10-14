package com.EmployeeManagment.Source.Exceptions;

/////class to manage TaskNotFoundError
public class TaskNotFoundException  extends  RuntimeException{
    public TaskNotFoundException(String message){ super(message);}
}
