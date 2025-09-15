package com.project.demo.ai.powered.recruitment.portal.service;

import java.util.List;

import com.project.demo.ai.powered.recruitment.portal.dto.UserDto;

public interface UserService {
    UserDto createUser(UserDto dto);
    UserDto getUser(Long id);
    List<UserDto> listUsers();
}
