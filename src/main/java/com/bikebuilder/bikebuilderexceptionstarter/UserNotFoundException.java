package com.bikebuilder.bikebuilderexceptionstarter;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends CustomException{

    public UserNotFoundException() {
        super("Пользователь не найден", HttpStatus.NOT_FOUND);
    }

}
