package com.online.library.onlinelibrarykata.user;

public record UserDTO(
        String username,
        String name,
        String email,
        String phone
) {}