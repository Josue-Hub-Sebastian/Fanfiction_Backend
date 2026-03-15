package com.fanfiction.userservice.service;

import com.fanfiction.userservice.dto.*;

public interface UserService {
    UserResponseDTO register(RegisterRequestDTO dto);
    String login(LoginRequestDTO dto);
    UserResponseDTO getByUsername(String username);
    UserResponseDTO getById(Long id);
}