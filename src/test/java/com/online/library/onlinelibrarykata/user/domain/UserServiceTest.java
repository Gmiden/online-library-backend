package com.online.library.onlinelibrarykata.user.domain;
import com.online.library.onlinelibrarykata.user.RegisterRequest;
import com.online.library.onlinelibrarykata.user.UserDTO;
import com.online.library.onlinelibrarykata.user.mapper.UserMapper;
import com.online.library.onlinelibrarykata.user.web.UserAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    private RegisterRequest registerRequest;
    private UserEntity userEntity;
    private UserDTO userDTO;

    @BeforeEach
    void setUp() {
        registerRequest = new RegisterRequest("testUser", "password123", "Test", "User", "test@example.com");
        userEntity = new UserEntity();
        userEntity.setUserName("testUser");
        userEntity.setPassword("encodedPassword");

        userDTO = new UserDTO("testUser", "Test", "User", "test@example.com");
    }

    @Test
    void register_ShouldThrowException_WhenUserAlreadyExists() {
        when(userRepository.findByUserName(registerRequest.username())).thenReturn(Optional.of(userEntity));

        UserAlreadyExistsException exception = assertThrows(
                UserAlreadyExistsException.class,
                () -> userService.register(registerRequest)
        );

        assertEquals("Username 'testUser' is already taken.", exception.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    void register_ShouldSaveUser_WhenUserDoesNotExist() {
        when(userRepository.findByUserName(registerRequest.username())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(registerRequest.password())).thenReturn("encodedPassword");
        when(userMapper.requestToEntity(registerRequest, "encodedPassword")).thenReturn(userEntity);
        when(userRepository.save(userEntity)).thenReturn(userEntity);
        when(userMapper.toDTO(userEntity)).thenReturn(userDTO);

        UserDTO result = userService.register(registerRequest);

        assertNotNull(result);
        assertEquals("testUser", result.username());
        verify(userRepository).save(userEntity);
    }

    @Test
    void validateLogin_ShouldReturnTrue_WhenCredentialsAreValid() {
        when(userRepository.findByUserName("testUser")).thenReturn(Optional.of(userEntity));
        when(passwordEncoder.matches("password123", "encodedPassword")).thenReturn(true);

        boolean isValid = userService.validateLogin("testUser", "password123");

        assertTrue(isValid);
    }

    @Test
    void validateLogin_ShouldReturnFalse_WhenPasswordIsIncorrect() {
        when(userRepository.findByUserName("testUser")).thenReturn(Optional.of(userEntity));
        when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

        boolean isValid = userService.validateLogin("testUser", "wrongPassword");

        assertFalse(isValid);
    }

    @Test
    void validateLogin_ShouldReturnFalse_WhenUserDoesNotExist() {
        when(userRepository.findByUserName("nonexistentUser")).thenReturn(Optional.empty());

        boolean isValid = userService.validateLogin("nonexistentUser", "password123");

        assertFalse(isValid);
    }

    @Test
    void findByUsername_ShouldReturnUserDTO_WhenUserExists() {
        when(userRepository.findByUserName("testUser")).thenReturn(Optional.of(userEntity));
        when(userMapper.toDTO(userEntity)).thenReturn(userDTO);

        Optional<UserDTO> result = userService.findByUsername("testUser");

        assertTrue(result.isPresent());
        assertEquals("testUser", result.get().username());
    }

    @Test
    void findByUsername_ShouldReturnEmptyOptional_WhenUserDoesNotExist() {
        when(userRepository.findByUserName("nonexistentUser")).thenReturn(Optional.empty());

        NoSuchElementException exception = assertThrows(
                NoSuchElementException.class,
                () -> userService.findByUsername("nonexistentUser"));
    }
}

