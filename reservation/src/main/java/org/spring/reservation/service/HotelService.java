package org.spring.reservation.service;

import org.spring.reservation.dto.HotelDto;

import java.util.List;

public interface HotelService {

    List<HotelDto> getHotels();
}
