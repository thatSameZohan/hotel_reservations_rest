package org.spring.reservation.service.impl;

import lombok.RequiredArgsConstructor;
import org.spring.reservation.client.HotelClient;
import org.spring.reservation.dto.HotelDto;
import org.spring.reservation.service.HotelService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelClient client;

    @Override
    public List<HotelDto> getHotels() {
        return client.findAll();
    }
}
