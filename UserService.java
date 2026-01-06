package com.hms.user.service;

import org.springframework.stereotype.Component;

import com.hms.user.dto.UserDto;

@Component
public interface UserService {
    public void registerUser(UserDto userDto);

    public UserDto loginUser(UserDto userDto);

    public UserDto getUserById(Long id);

    public void updateUser(UserDto userDto);
    public UserDto getUser(String email);
}
