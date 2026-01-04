package com.example.springbootdemo.controller;

import com.example.springbootdemo.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")

public class HelloController {

    List<User> users = new ArrayList<>(
         List.of(
                 new User(34L, "Magomedov Magomed", "mag@m.ru"),
                 new User(35L, "Michael Michael", "mich@aa.com"),
                 new User(36L, "Djon Lenin", "lenin@vk.com")
         )
    );

    @GetMapping("/greet")
    public String sayHello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/greet/{name}")
    public String sayHello(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return users;
    }

    @PostMapping("/users")
    public List<User> addUser(@RequestBody User user) {
        users.add(user);
        return users;
    }
}
