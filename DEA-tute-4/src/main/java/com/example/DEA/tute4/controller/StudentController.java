package com.example.DEA.tute4.controller;

import com.example.DEA.tute4.model.AppUser;
import com.example.DEA.tute4.model.Student;
import com.example.DEA.tute4.repository.StudentRepository;
import com.example.DEA.tute4.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 1. Create User
    @PostMapping("/register-user")
    public String registerUser(@RequestBody AppUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // Password encrypt කරනවා
        userRepository.save(user);
        return "User Registered Successfully!";
    }

    // 2. Add Student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // 3. Get All Students (Pagination & Sorting)
    // URL: /students?page=0&size=5&sortBy=gpa
    @GetMapping
    public Page<Student> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {

        return studentRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }
}