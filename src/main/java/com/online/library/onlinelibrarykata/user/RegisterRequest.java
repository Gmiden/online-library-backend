package com.online.library.onlinelibrarykata.user;

public record RegisterRequest(
        String username,
        String password,
        String name,
        String email,
        String phone
) {}
