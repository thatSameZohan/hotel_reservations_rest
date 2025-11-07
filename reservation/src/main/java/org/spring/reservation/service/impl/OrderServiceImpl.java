package org.spring.reservation.service.impl;

import lombok.RequiredArgsConstructor;
import org.spring.reservation.client.HotelClient;
import org.spring.reservation.client.OrderClient;
import org.spring.reservation.dto.*;
import org.spring.reservation.service.OrderService;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {

    private final HotelClient hotelClient;
    private final OrderClient orderClient;

    @Override
    public OrderDto createOrder(OrderDto dto) {

        hotelClient.book(dto.getHotelId(),new OrderCountDto(dto.getCount()));

        return orderClient.save(dto);

//        var hotelDto=restTemplate.getForObject("http://127.0.0.1:8082/hotel/"+dto.getHotelId(), HotelDto.class);
    }
}
