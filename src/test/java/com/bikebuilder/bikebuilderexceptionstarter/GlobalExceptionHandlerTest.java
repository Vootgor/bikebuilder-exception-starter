package com.bikebuilder.bikebuilderexceptionstarter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TestController.class)
public class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testInvalidEmailException() throws Exception {
        mockMvc.perform(get("/test-email"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message").value("Введён не корре @email.com"));
    }

    @Test
    void testInvalidPasswordException() throws Exception {
        mockMvc.perform(get("/test-password"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message").value("Пароль должен быть не менее 6 символов"));
    }

    @Test
    void testUserNotFoundException() throws Exception {
        mockMvc.perform(get("/test-user"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").value("Пользователь не найден"));
    }

}
