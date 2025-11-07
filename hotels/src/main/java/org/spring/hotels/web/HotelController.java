package org.spring.hotels.web;

import lombok.RequiredArgsConstructor;
import org.spring.hotels.dto.HotelDto;
import org.spring.hotels.dto.OrderDto;
import org.spring.hotels.dto.OrderResult;
import org.spring.hotels.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@RequestMapping("/hotel")
@RequiredArgsConstructor
@RestController
public class HotelController {

    private final HotelService service;

    @PostMapping
    public HotelDto save(@RequestBody HotelDto hotelDto) {
        return service.save(hotelDto);
    }

    @GetMapping("/{id}")
    public HotelDto findById(@PathVariable(name = "id") String id) {
        return service.findById(UUID.fromString(id));
    }

    @GetMapping
    public List<HotelDto> findAll() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public OrderResult order(@PathVariable(name = "id")UUID id, @RequestBody OrderDto orderDto) {
        return service.order(id, orderDto.getCount());
    }
}
