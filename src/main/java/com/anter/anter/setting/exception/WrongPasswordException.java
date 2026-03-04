package com.anter.anter.setting.exception;

public class WrongPasswordException extends RuntimeException{
  public WrongPasswordException(String message){
      super(message);
  }
}
