package com.example.springbootdemo.repository;

import com.example.springbootdemo.model.User;

import java.util.List;

public interface UserRepository {
    List<User> getAll();
}
