package com.banking.cards.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class CardAlreadyExistsException extends RuntimeException{
    public CardAlreadyExistsException(String message){
        super(message);
    }
}
