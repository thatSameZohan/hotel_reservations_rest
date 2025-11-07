package org.spring.orders.service;

import org.spring.orders.dto.OrderDto;
import java.util.List;
import java.util.UUID;

public interface OrderService {

    OrderDto save(OrderDto dto);

    List<OrderDto> findAll(UUID userId);
}
