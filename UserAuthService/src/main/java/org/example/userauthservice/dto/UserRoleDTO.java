package org.example.userauthservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserRoleDTO {

    private UserDTO user;
    private List<RoleDTO> roles;
}
