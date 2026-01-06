package com.hms.user.dto;


import com.hms.user.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long Id;
    @NotBlank(message = "Name is mandatory")
    private String name;
    @Email(message = "Enter valid email")
    @NotBlank(message = "Email is mandatory")
    private String email;
    @NotBlank(message = "Password is mandatory")
    private String password;
    private Roles role;

    public User toEntity(){
        return new User(this.Id, this.name, this.email, this.password, this.role);
    }
}
