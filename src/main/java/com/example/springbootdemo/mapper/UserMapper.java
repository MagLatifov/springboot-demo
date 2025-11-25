package com.example.springbootdemo.mapper;

import com.example.springbootdemo.dto.UserDTO;
import com.example.springbootdemo.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "name", target = "username")
    UserDTO toDTO(User user);

    @Mapping(source = "username", target = "name")
    User toUser(UserDTO dto);
}
