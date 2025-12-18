package org.example.userauthservice.controller;

import org.example.userauthservice.dto.RoleDTO;
import org.example.userauthservice.dto.UserDTO;
import org.example.userauthservice.dto.UserRoleDTO;
import org.example.userauthservice.models.Role;
import org.example.userauthservice.models.User;
import org.example.userauthservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    public UserDTO UserToUserDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        return userDTO;
    }

    private List<Role> RolesDTOTORoles(List<RoleDTO> rolesDTO) {
        List<Role> roles = new ArrayList<>();
        for(RoleDTO roleDTO : rolesDTO) {
            Role role = new Role();
            role.setRoleName(roleDTO.getRole());
            roles.add(role);
        }
        return roles;
    }

    private List<RoleDTO> RoleTORoleDTO(List<Role> roles) {
        List<RoleDTO> rolesDTOs = new ArrayList<>();
        for(Role role : roles) {
            RoleDTO roleDTO = new RoleDTO();
            roleDTO.setRole(role.getRoleName());
            rolesDTOs.add(roleDTO);
        }
        return rolesDTOs;
    }

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        User user = userService.getUserByID(id);
        return UserToUserDTO(user);
    }

    @GetMapping("roles/{id}")
    public UserRoleDTO getRoles(@PathVariable Long id) {
        User user = userService.getUserByID(id);
        List<Role> roles = user.getRoles();

        UserRoleDTO userRoleDTO = new UserRoleDTO();
        userRoleDTO.setUser(UserToUserDTO(user));
        userRoleDTO.setRoles(RoleTORoleDTO(roles));

        return userRoleDTO;
    }

    @PostMapping("/{id}")
    public UserDTO updateUserRoles(@PathVariable Long id, @RequestBody List<RoleDTO> rolesDTOs) {
        List<Role> roles = RolesDTOTORoles(rolesDTOs);
        User user = userService.updateUserRoles(id,roles);
        return UserToUserDTO(user);
    }


}
