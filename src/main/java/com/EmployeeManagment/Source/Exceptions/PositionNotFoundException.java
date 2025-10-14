package com.EmployeeManagment.Source.Exceptions;




//// This class allow to manager the PositionNotFoundError
public class PositionNotFoundException  extends RuntimeException{
  public PositionNotFoundException (String message){ super(message) ;}
}
