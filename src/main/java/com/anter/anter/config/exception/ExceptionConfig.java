package com.anter.anter.config.exception;

import com.anter.anter.dto.user.exception.ExceptionModel;
import com.anter.anter.dto.user.exception.ExceptionValidationModel;
import com.anter.anter.setting.exception.*;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.transaction.SystemException;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

import java.util.*;
@RestControllerAdvice
public class ExceptionConfig  {
    private String extractRootCauseMessage(Throwable throwable) {
        Throwable rootCause = throwable;
        while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
            rootCause = rootCause.getCause();
        }
        return rootCause.getMessage();
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionModel> handleException(Exception e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ExceptionModel(HttpStatus.BAD_REQUEST
                        , e.getMessage()));
    }
@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ExceptionValidationModel>> handleException(MethodArgumentNotValidException m){
  List<ObjectError> obe =  m.getBindingResult().getAllErrors();
  List<ExceptionValidationModel> exceptionValidationModels = new ArrayList<>();
  for(ObjectError objectError:obe){
      String fieldName = ((FieldError)objectError).getField();
      String objectErrors = objectError.getDefaultMessage();
      ExceptionValidationModel exceptionValidationModel = new ExceptionValidationModel();
      exceptionValidationModel.setFieldName(fieldName);
      exceptionValidationModel.setMessage(objectErrors);
      exceptionValidationModel.setHttpStatus(HttpStatus.METHOD_NOT_ALLOWED);
      exceptionValidationModels.add(exceptionValidationModel);
  }
   return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(exceptionValidationModels);
}


    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ExceptionModel> handleSystemException(SystemException systemException){

        return  ResponseEntity.ok(new ExceptionModel(HttpStatus.BAD_REQUEST
                , systemException.getMessage()));
    }
    @ExceptionHandler(HttpClientErrorException.Forbidden.class)
    public ResponseEntity<ExceptionModel> forBiddinmException( HttpClientErrorException.Forbidden systemException){
        return  ResponseEntity.ok(new ExceptionModel(HttpStatus.FORBIDDEN
                , systemException.getMessage()));
    }
    @ExceptionHandler(SameEmailException.class)
    public ResponseEntity<ExceptionModel> HandleRunTimeExp(RuntimeException r){
       String message = extractRootCauseMessage(r);
        return
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ExceptionModel(HttpStatus.NO_CONTENT
                        , message));
    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ExceptionModel> handlePassExp(AuthenticationException p){
        return ResponseEntity.ok(new ExceptionModel(
                HttpStatus.NON_AUTHORITATIVE_INFORMATION
                , p.getMessage()));
    }
    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<ExceptionModel> handleEmailNotFound(EmailNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ExceptionModel(HttpStatus.NOT_FOUND, e.getMessage()));
    }

    @ExceptionHandler(WrongPasswordException.class)
    public ResponseEntity<ExceptionModel> handleInvalidPassword(WrongPasswordException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ExceptionModel(HttpStatus.UNAUTHORIZED, e.getMessage()));
    }
    @ExceptionHandler(EmailNotActiveException.class)
    public ResponseEntity<ExceptionModel> handleNotActive(EmailNotActiveException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ExceptionModel(HttpStatus.UNAUTHORIZED, e.getMessage()));
    }

    @ExceptionHandler(LicenceExpirationDateException.class)
    public ResponseEntity<ExceptionModel> handleExpDate(LicenceExpirationDateException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ExceptionModel(HttpStatus.UNAUTHORIZED, e.getMessage()));
    }
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ExceptionModel> handleExpiredJwtException(ExpiredJwtException ex) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ExceptionModel(HttpStatus.UNAUTHORIZED,"Token has expired: " + ex.getMessage()));
    }
}

