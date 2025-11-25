package com.example.springbootdemo.repository;

import com.example.springbootdemo.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final List<User> users = new ArrayList<>(
            List.of(
                    new User(34L, "Magomedov Magomed", 56),
                    new User(35L, "Michael Michael", 45),
                    new User(36L, "Djon Lenin", 60)
            )
    );

    @Override
    public List<User> getAll() {
        return users;
    }

}
