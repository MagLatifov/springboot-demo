package com.example.springbootdemo.mapper;

import com.example.springbootdemo.dto.OrderBaseDTO;
import com.example.springbootdemo.model.OrderBase;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderBaseMapper {

    @Mapping(source = "orderAmount", target = "totalAmount")
    OrderBaseDTO toOrderBaseDTO(OrderBase entity);

    @Mapping(source = "totalAmount", target = "orderAmount")
    OrderBase toOrderBase(OrderBaseDTO dto);

}
