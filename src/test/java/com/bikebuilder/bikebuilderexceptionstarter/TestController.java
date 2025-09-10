package com.bikebuilder.bikebuilderexceptionstarter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test-email")
    public String testEmail() {
        throw new InvalidEmailException();
    }

    @GetMapping("/test-password")
    public String testPassword() {
        throw new InvalidPasswordException();
    }

    @GetMapping("/test-user")
    public String testUser() {
        throw new UserNotFoundException();
    }
}
