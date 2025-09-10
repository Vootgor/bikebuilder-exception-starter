package com.bikebuilder.bikebuilderexceptionstarter;

import org.springframework.http.HttpStatus;

public class InvalidPasswordException extends CustomException{

    public InvalidPasswordException() {
        super("Пароль должен быть не менее 6 символов", HttpStatus.BAD_REQUEST);
    }
}
