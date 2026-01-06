package com.hms.user.jwt;

import com.hms.user.dto.Roles;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.Data;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Roles role;
    private String name;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        if (role == null) return Collections.emptyList();
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));

    }
}
