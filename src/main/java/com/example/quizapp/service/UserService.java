package com.example.quizapp.service;

import com.example.quizapp.dto.UserRegistrationDto;
import com.example.quizapp.entity.User;

public interface UserService {
    User save(UserRegistrationDto registrationDto);
}
