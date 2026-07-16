package com.prospera.finance.user.dto;

import com.prospera.finance.common.enums.UserRole;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private UserRole role;
}