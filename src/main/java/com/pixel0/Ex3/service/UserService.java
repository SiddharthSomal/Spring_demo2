package com.pixel0.Ex3.service;

import org.springframework.stereotype.Service;
import com.pixel0.Ex3.model.User;
import java.util.Arrays;
import java.util.*;

@Service
public class UserService {
    private final List<User> userList = new ArrayList<>(Arrays.asList(
            new User(1,"Siddharth",3,"CE"),
            new User(2,"Shubh",22,"CSE")
        ));
    public List<User> getUserList(){
        return userList;
    }
    public void addUser(User user){
        userList.add(user);
    }
}
