package com.online.library.onlinelibrarykata.user.domain;
import com.online.library.onlinelibrarykata.user.RegisterRequest;
import com.online.library.onlinelibrarykata.user.UserDTO;
import com.online.library.onlinelibrarykata.user.mapper.UserMapper;
import com.online.library.onlinelibrarykata.user.web.UserAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;

    }

    public UserDTO register(RegisterRequest request) {
        if (userRepository.findByUserName(request.username()).isPresent()) {
            throw new UserAlreadyExistsException("Username '" + request.username() + "' is already taken.");
        }
        String encodedPassword = passwordEncoder.encode(request.password());
        UserEntity result =userRepository.save(userMapper.requestToEntity(request,encodedPassword));

       return userMapper.toDTO(result);
    }

    public boolean validateLogin(String username, String rawPassword) {
        Optional<UserEntity> user = userRepository.findByUserName(username);
        return user.isPresent() && passwordEncoder.matches(rawPassword, user.get().getPassword());
    }
    public Optional<UserDTO> findByUsername(String username) {
        Optional<UserEntity> user = userRepository.findByUserName(username);
        return Optional.of(userMapper.toDTO(user.get()));
    }
}

