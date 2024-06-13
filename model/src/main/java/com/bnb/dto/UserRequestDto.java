package com.bnb.dto;

import com.bnb.UserStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {
    private String name;
    private String firstName;
    private String secondName;
    private String email;
    private String address;
    private String phone;
    private String password;
    private UserStatus status;
    private int ci;
}
