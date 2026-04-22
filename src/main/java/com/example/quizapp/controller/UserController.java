package com.example.quizapp.controller;

import com.example.quizapp.repository.CategoryRepository;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private final QuizRepository quizRepository;
    private final CategoryRepository categoryRepository;

    public UserController(QuizRepository quizRepository, CategoryRepository categoryRepository) {
        this.quizRepository = quizRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/dashboard")
    public String userDashboard(Model model) {
        // Show categories and PUBLISHED quizzes to students
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("quizzes", quizRepository.findByStatus("PUBLISHED"));
        return "user-dashboard";
    }
}
