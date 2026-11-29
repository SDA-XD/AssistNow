
package com.klu.auth;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.klu.auth.controller.AuthController;
import com.klu.auth.model.User;
import com.klu.auth.service.UserService;

@WebMvcTest(AuthController.class)
public class AuthControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserService service;

    @Test
    void signupTest() throws Exception {

        when(service.signUpService(any(User.class)))
                .thenReturn(Map.of("message", "User registered successfully"));

        mockMvc.perform(post("/auth/signup")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));
    }

    @Test
    void signinTest() throws Exception {

        when(service.signinService(anyMap()))
                .thenReturn(Map.of("message", "Login successful"));

        mockMvc.perform(post("/auth/signin")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"customer1\",\"password\":\"1234\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Login successful"));
    }

    @Test
    void validateTest() throws Exception {

        when(service.validateToken("sampletoken"))
                .thenReturn(Map.of("message", "Token Valid"));

        mockMvc.perform(get("/auth/validate")
                .header("Authorization", "Bearer sampletoken"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Token Valid"));
    }

    @Test
    void invalidTokenTest() throws Exception {

        when(service.validateToken("invalidtoken"))
                .thenThrow(new RuntimeException());

        mockMvc.perform(get("/auth/validate")
                .header("Authorization", "Bearer invalidtoken"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(401))
                .andExpect(jsonPath("$.message").value("Token Invalid or Expired"));
    }

    @Test
    void createUserTest() throws Exception {

        when(service.createUser(any(User.class), eq("admintoken")))
                .thenReturn(Map.of("message", "User created successfully"));

        mockMvc.perform(post("/auth/create-user")
                .header("Authorization", "Bearer admintoken")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User created successfully"));
    }
}
