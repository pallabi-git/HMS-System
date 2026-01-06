package com.hms.user.jwt;

import com.hms.user.dto.UserDto;
import com.hms.user.exception.HmsException;
import com.hms.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        try {
            UserDto user = userService.getUser(email);
            return new CustomUserDetails(user.getId(), user.getEmail(), user.getEmail(),
                    user.getPassword(), user.getRole(), user.getName());
        } catch (HmsException e) {
            e.printStackTrace();
        }
        return null;
    }
}
