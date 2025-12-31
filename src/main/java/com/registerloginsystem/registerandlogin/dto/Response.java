package com.registerloginsystem.registerandlogin.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.registerloginsystem.registerandlogin.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {
    //generic
    private int status;
    private String message;

    //login response
    private String token;
    private Role role;
    private Boolean isActive;
    private String expirationDate;

    private List<UserDto> usersDto;
}
