package org.spring.orders.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.spring.orders.domain.OrderEntity;
import org.spring.orders.dto.OrderDto;

import java.util.List;


@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDto toDto(OrderEntity entity);

    @Mapping(target = "status", constant = "NEW")
    OrderEntity toEntity(OrderDto dto);

    List<OrderDto> toDtos(List<OrderEntity> entities);

}
