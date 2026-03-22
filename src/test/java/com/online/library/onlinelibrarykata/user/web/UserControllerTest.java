package com.online.library.onlinelibrarykata.user.web;

import com.online.library.onlinelibrarykata.user.LoginRequest;
import com.online.library.onlinelibrarykata.user.RegisterRequest;
import com.online.library.onlinelibrarykata.user.UserDTO;
import com.online.library.onlinelibrarykata.user.domain.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class UserControllerTest {

    private UserController userController;

    @Mock
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userController = new UserController(userService);
    }

    @Test
    void register_ShouldReturnCreatedResponse() {
        // Arrange
        RegisterRequest request = new RegisterRequest("testUser", "password123","testName" ,"test@example.com","04578965");
        UserDTO userDTO = new UserDTO( "testUser", "testName" ,"test@example.com","045789654");

        when(userService.register(any(RegisterRequest.class))).thenReturn(userDTO);

        // Act
        ResponseEntity<UserDTO> response = userController.register(request);

        // Assert
        assertEquals(201, response.getStatusCodeValue());
        assertEquals("testUser", response.getBody().username());
        assertEquals("test@example.com", response.getBody().email());
    }

    @Test
    void login_ShouldReturnOkResponse_WhenAuthenticated() {
        // Arrange
        LoginRequest request = new LoginRequest("testUser", "password123");
        UserDTO userDTO = new UserDTO( "testUser", "testName" ,"test@example.com","04578965");

        when(userService.validateLogin("testUser", "password123")).thenReturn(true);
        when(userService.findByUsername("testUser")).thenReturn(Optional.of(userDTO));

        // Act
        ResponseEntity<?> response = userController.login(request);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("testUser", ((UserDTO) response.getBody()).username());
        assertEquals("test@example.com", ((UserDTO) response.getBody()).email());
    }

    @Test
    void login_ShouldReturnUnauthorizedResponse_WhenNotAuthenticated() {
        // Arrange
        LoginRequest request = new LoginRequest("testUser", "wrongPassword");

        when(userService.validateLogin("testUser", "wrongPassword")).thenReturn(false);

        // Act
        ResponseEntity<?> response = userController.login(request);

        // Assert
        assertEquals(401, response.getStatusCodeValue());
        assertEquals("Invalid username or password", response.getBody());
    }

    @Test
    void login_ShouldReturnNotFoundResponse_WhenUserDoesNotExist() {
        // Arrange
        LoginRequest request = new LoginRequest("nonExistingUser", "password123");

        when(userService.validateLogin("nonExistingUser", "password123")).thenReturn(true);
        when(userService.findByUsername("nonExistingUser")).thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> response = userController.login(request);

        // Assert
        assertEquals(404, response.getStatusCodeValue());
        assertNull(response.getBody());
    }
}
