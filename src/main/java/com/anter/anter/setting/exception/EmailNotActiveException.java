package com.anter.anter.setting.exception;

public class EmailNotActiveException extends RuntimeException{
    public EmailNotActiveException(String message){
        super(message);
    }
}
