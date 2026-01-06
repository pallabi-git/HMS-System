package com.hms.user.service;

import com.hms.user.entity.User;
import com.hms.user.exception.HmsException;
import com.hms.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hms.user.dto.UserDto;

import java.util.Optional;

@Service("UserService")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void registerUser(UserDto userDto) {
        Optional<User> optUser = userRepository.findByEmail(userDto.getEmail());
        if (optUser.isPresent()) {
            throw new HmsException("USER_ALREADY_EXIST");
        }
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userRepository.save(userDto.toEntity());
    }

    @Override
    public UserDto loginUser(UserDto userDto) {
        User user = userRepository.findByEmail(userDto.getEmail()).orElseThrow(() -> {
            throw new HmsException("USER_NOT_FOUND");
        });
        if (!passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {
            throw new HmsException("INVALID_CREDENTIALS");
        }
        user.setPassword(null);
        return user.toUserDto();
    }

    @Override
    public UserDto getUserById(Long id) {

        User user = userRepository.findById(id).orElseThrow(() -> {
            throw new HmsException("USER_NOT_FOUND");
        });
        return user.toUserDto();
    }

    @Override
    public void updateUser(UserDto userDto) {
        // TODO Auto-generated method stub
        System.out.println("Updating user: " + userDto);
    }

    @Override
    public UserDto getUser(String email) {
        return userRepository.findByEmail(email).orElseThrow(() ->
                new HmsException("USER_NOT_FOUND")).toUserDto();
    }

}
