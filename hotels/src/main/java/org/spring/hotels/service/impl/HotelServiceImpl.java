package org.spring.hotels.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.spring.hotels.dto.HotelDto;
import org.spring.hotels.dto.OrderResult;
import org.spring.hotels.exc.HotelCommonException;
import org.spring.hotels.mapper.HotelMapper;
import org.spring.hotels.repository.HotelRepository;
import org.spring.hotels.service.HotelService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@RequiredArgsConstructor
@Service
public class HotelServiceImpl implements HotelService {

    @Value("${app.hotel.enabled:true}")
    private boolean enabled;

    private final HotelRepository repo;
    private final HotelMapper mapper;

    @Override
    public HotelDto save(HotelDto dto) {
        var entity = mapper.toEntity(dto);
        var result = repo.save(entity);
        return mapper.toDto(result);
    }

    @Override
    public HotelDto findById(UUID id) {
        var result = repo.findById(id).orElseThrow();
        return mapper.toDto(result);
    }

    @Override
    public List<HotelDto> findAll() {

        if(!enabled){
            throw new HotelCommonException(808201, "service is unavailable");
        }

        return mapper.toDtos(repo.findAll());
    }

    @Override
    @Transactional
    public OrderResult order(UUID hotelId, Integer count) {

        var hotelById = repo.findById(hotelId);

        if(hotelById.isEmpty()) {
            throw  new HotelCommonException(808202, "unknown hotel");
        }

        var hotel = hotelById.get();

        if(hotel.getCount() < count) {
            throw  new HotelCommonException(808203, "There are not enough rooms in the hotel. Needed : "+ count + " but found : "+ hotel.getCount());
        }

        hotel.setCount(hotel.getCount() - count);

        return new OrderResult(true);
    }
}
