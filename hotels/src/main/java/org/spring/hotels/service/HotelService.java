package org.spring.hotels.service;

import org.spring.hotels.dto.HotelDto;
import org.spring.hotels.dto.OrderResult;

import java.util.List;
import java.util.UUID;

public interface HotelService {

    HotelDto save(HotelDto dto);

    HotelDto findById(UUID id);

    List<HotelDto> findAll();

    OrderResult order(UUID hotelId, Integer count);
}
