package com.mindscope.userservice.controller;

import com.mindscope.userservice.Controller.HomeController;
import com.mindscope.userservice.Controller.UserController;
import com.mindscope.userservice.Model.DAO.ServiceImpl.UserServiceImpl;
import com.mindscope.userservice.Model.RequestDto.UserInboundDTO;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;

@SpringJUnitConfig
class HomeControllerTest {

    @Mock
    private UserServiceImpl userServiceImpl;

    @InjectMocks
    private HomeController homeController;

    @Test
    void testSaveUser_Success() {
        UserInboundDTO dto = new UserInboundDTO("john123", "john@example.com", "password123");

        ResponseEntity<Map<String, String>> response = homeController.saveUser(dto);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("User created successfully", response.getBody().get("message"));

        Mockito.verify(userServiceImpl, Mockito.times(1)).saveUser(any(UserInboundDTO.class));
    }

    @Test
    void testSaveUser_DataIntegrityViolation() {
        UserInboundDTO dto = new UserInboundDTO("john123", "john@example.com", "password123");

        Mockito.doThrow(new DataIntegrityViolationException("Duplicate username"))
                .when(userServiceImpl).saveUser(any(UserInboundDTO.class));

        ResponseEntity<Map<String, String>> response = homeController.saveUser(dto);

        assertEquals(400, response.getStatusCodeValue());
        assertEquals("Duplicate username", response.getBody().get("message"));
    }

    @Test
    void testSaveUser_GenericException() {
        UserInboundDTO dto = new UserInboundDTO("john123", "john@example.com", "password123");

        Mockito.doThrow(new RuntimeException("DB down"))
                .when(userServiceImpl).saveUser(any(UserInboundDTO.class));

        ResponseEntity<Map<String, String>> response = homeController.saveUser(dto);

        assertEquals(500, response.getStatusCodeValue());
        assertEquals("Error creating user: DB down", response.getBody().get("message"));
    }

}