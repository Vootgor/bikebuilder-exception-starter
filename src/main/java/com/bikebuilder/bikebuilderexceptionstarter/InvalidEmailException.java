package com.bikebuilder.bikebuilderexceptionstarter;

import org.springframework.http.HttpStatus;

public class InvalidEmailException extends CustomException{

    public InvalidEmailException() {
        super("Введён не корректный email. Формат ввода - email@email.com", HttpStatus.BAD_REQUEST);
    }
}
