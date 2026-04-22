package com.example.quizapp.service;

import com.example.quizapp.dto.UserRegistrationDto;
import com.example.quizapp.entity.Role;
import com.example.quizapp.entity.User;
import com.example.quizapp.repository.RoleRepository;
import com.example.quizapp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User save(UserRegistrationDto registrationDto) {
        User user = new User();
        user.setName(registrationDto.getName());
        user.setEmail(registrationDto.getEmail());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));

        // Assign role based on form selection (e.g. ROLE_ADMIN or ROLE_USER)
        String roleName = registrationDto.getRole() != null && registrationDto.getRole().equals("ROLE_ADMIN") 
                            ? "ROLE_ADMIN" : "ROLE_USER";

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found. Ensure Seeder ran successfully."));
        user.setRole(role);

        return userRepository.save(user);
    }
}
