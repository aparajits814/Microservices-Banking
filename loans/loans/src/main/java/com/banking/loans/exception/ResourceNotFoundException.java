package com.banking.loans.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String resourceName, String feildValue, String value){
        super(String.format("%s not Found for %s : %s",resourceName,feildValue,value));
    }
}
