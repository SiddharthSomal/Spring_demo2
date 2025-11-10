package com.pixel0.Ex3.controller;

import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pixel0.Ex3.model.User;
import java.util.*;
import com.pixel0.Ex3.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    UserController(UserService userService){
        this.userService = userService;
    }

    @JsonView(User.teacher.class)
    @GetMapping("/teacher")
    public List<User> getTeacherList(){
        return userService.getUserList();
    }

    @JsonView(User.student.class)
    @GetMapping("/student")
    public List<User> getStudentList(){
        return userService.getUserList();
    }
}
