package org.spring.reservation.service;

import org.spring.reservation.dto.OrderDto;

public interface OrderService {

    OrderDto createOrder(OrderDto dto);
}
