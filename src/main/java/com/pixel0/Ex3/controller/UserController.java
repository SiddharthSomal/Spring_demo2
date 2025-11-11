package com.pixel0.Ex3.controller;

import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.web.bind.annotation.*;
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

    @GetMapping("/find_{name}")
    public User getUser(@PathVariable String name){
        List<User> list = userService.getUserList();
        for(User user : list){
            if(user.getName().equals(name)){
                return user;
            }
        }
        return null;
    }
    @PostMapping("/add")
    public String addUser(@RequestBody User user){
        userService.addUser(user);
        return "User added successfully "+user.getName();
    }
}
