package com.example.quizapp.controller;

import com.example.quizapp.entity.Category;
import com.example.quizapp.entity.User;
import com.example.quizapp.entity.Role;
import com.example.quizapp.repository.CategoryRepository;
import com.example.quizapp.repository.QuizRepository;
import com.example.quizapp.repository.ResultRepository;
import com.example.quizapp.repository.UserRepository;
import com.example.quizapp.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Collections;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CategoryRepository categoryRepository;
    private final QuizRepository quizRepository;
    private final ResultRepository resultRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(CategoryRepository categoryRepository, 
                           QuizRepository quizRepository, 
                           ResultRepository resultRepository,
                           UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.quizRepository = quizRepository;
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("categoryCount", categoryRepository.count());
        model.addAttribute("quizCount", quizRepository.count());
        model.addAttribute("resultCount", resultRepository.count());
        return "admin-dashboard";
    }

    // --- Category Management ---
    
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin-categories";
    }

    @GetMapping("/categories/new")
    public String showCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "admin-category-form";
    }

    @PostMapping("/categories")
    public String saveCategory(@ModelAttribute("category") Category category) {
        categoryRepository.save(category);
        return "redirect:/admin/categories";
    }

    // --- User Registration ---
    @GetMapping("/users/new")
    public String showCreateUserForm(Model model) {
        model.addAttribute("user", new User());
        return "admin-user-form";
    }

    @PostMapping("/users")
    public String saveUser(@ModelAttribute("user") User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role userRole = roleRepository.findByName("ROLE_USER").orElseGet(() -> {
            Role newRole = new Role();
            newRole.setName("ROLE_USER");
            return roleRepository.save(newRole);
        });
        user.setRole(userRole);
        userRepository.save(user);
        return "redirect:/admin/dashboard?registrationSuccess";
    }

    // --- Quiz Management ---
    
    @GetMapping("/quizzes")
    public String listQuizzes(Model model) {
        model.addAttribute("quizzes", quizRepository.findAll());
        return "admin-quizzes";
    }

    @GetMapping("/quizzes/new")
    public String showQuizForm(Model model) {
        model.addAttribute("quiz", new com.example.quizapp.entity.Quiz());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin-quiz-form";
    }

    @PostMapping("/quizzes")
    public String saveQuiz(@ModelAttribute("quiz") com.example.quizapp.entity.Quiz quiz) {
        quizRepository.save(quiz);
        return "redirect:/admin/quizzes";
    }
}
