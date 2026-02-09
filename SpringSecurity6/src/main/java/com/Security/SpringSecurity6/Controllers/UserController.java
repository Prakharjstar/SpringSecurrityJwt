package com.Security.SpringSecurity6.Controllers;

import com.Security.SpringSecurity6.Entity.User;
import com.Security.SpringSecurity6.Service.UserService;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public User Register(@RequestBody User user){
        System.out.println(user);
        return userService.Register(user);

    }

    @GetMapping("/users")
      public List<User> AllUser(){
        return userService.show();
      }

      @PostMapping("/login")
      public String login(@RequestBody User user){
        return userService.verify(user);

      }
}
