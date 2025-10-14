package com.EmployeeManagment.Source.Exceptions;

public class DuplicateTaskInsertedException extends RuntimeException{
    public DuplicateTaskInsertedException(String message){
            super(message);
    }
}
