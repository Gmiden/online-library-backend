package com.online.library.onlinelibrarykata.user.mapper;
import com.online.library.onlinelibrarykata.user.RegisterRequest;
import com.online.library.onlinelibrarykata.user.UserDTO;
import com.online.library.onlinelibrarykata.user.domain.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserEntity requestToEntity(RegisterRequest request,String encodedPassword) {
        return new UserEntity(
                request.username(),
                encodedPassword,
                request.name(),
                request.email(),
                request.phone()
        );
    }

    public UserDTO toDTO(UserEntity user) {
        return new UserDTO(
                user.getUserName(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
