package org.example.userauthservice.service;

import org.example.userauthservice.models.Role;
import org.example.userauthservice.models.User;
import org.example.userauthservice.repository.RoleRepository;
import org.example.userauthservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    public User getUserByID(Long id){
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            return null;
        }
        return userOptional.get();
    }

    public User updateUserRoles(Long id, List<Role> roles){
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            return null;
        }
        User user = userOptional.get();

        for(Role role : roles){
            Optional<Role> roleOptional = roleRepository.findByRoleName(role.getRoleName());
            if(roleOptional.isEmpty()){
                roleRepository.save(role);
            }
        }
        user.setRoles(roles);
        return userRepository.save(user);
    }
}
