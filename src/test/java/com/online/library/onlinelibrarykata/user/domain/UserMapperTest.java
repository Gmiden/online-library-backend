package com.online.library.onlinelibrarykata.user.domain;

import com.online.library.onlinelibrarykata.user.RegisterRequest;
import com.online.library.onlinelibrarykata.user.UserDTO;
import com.online.library.onlinelibrarykata.user.domain.UserEntity;
import com.online.library.onlinelibrarykata.user.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private UserMapper userMapper;

    @BeforeEach
    void setUp() {
        userMapper = new UserMapper();
    }

    @Test
    void requestToEntity_ShouldMapCorrectly() {
        // Given
        RegisterRequest request = new RegisterRequest(
                "testUser",
                "password123",
                "John Doe",
                "john.doe@example.com",
                "1234567890"
        );
        String encodedPassword = "encodedPassword123";

        // When
        UserEntity userEntity = userMapper.requestToEntity(request, encodedPassword);

        // Then
        assertNotNull(userEntity);
        assertEquals("testUser", userEntity.getUserName());
        assertEquals(encodedPassword, userEntity.getPassword()); // Ensure password is encoded
        assertEquals("John Doe", userEntity.getName());
        assertEquals("john.doe@example.com", userEntity.getEmail());
        assertEquals("1234567890", userEntity.getPhone());
    }

    @Test
    void toDTO_ShouldMapCorrectly() {
        // Given
        UserEntity userEntity = new UserEntity();
        userEntity.setUserName("testUser");
        userEntity.setPassword("encodedPassword123");
        userEntity.setName("John Doe");
        userEntity.setEmail("john.doe@example.com");
        userEntity.setPhone("1234567890");

        // When
        UserDTO userDTO = userMapper.toDTO(userEntity);

        // Then
        assertNotNull(userDTO);
        assertEquals("testUser", userDTO.username());
        assertEquals("John Doe", userDTO.name());
        assertEquals("john.doe@example.com", userDTO.email());
        assertEquals("1234567890", userDTO.phone());
    }
}
