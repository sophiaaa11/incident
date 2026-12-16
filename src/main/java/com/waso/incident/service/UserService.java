package com.waso.incident.service;

import java.util.List;

import com.waso.incident.entity.dto.UserCreateDto;
import com.waso.incident.entity.dto.UserDto;

public interface UserService {
    List<UserDto> allUsers();
    UserDto user(Long id);
    UserDto createUser(UserCreateDto dto);
}
