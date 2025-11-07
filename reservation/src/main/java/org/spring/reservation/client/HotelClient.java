package org.spring.reservation.client;

import org.spring.reservation.config.FeignConfiguration;
import org.spring.reservation.dto.HotelDto;
import org.spring.reservation.dto.OrderCountDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@FeignClient(name="hotel-client", url= "http://127.0.0.1:8082", path = "/hotel")
public interface HotelClient {

    @GetMapping
    List<HotelDto> findAll();

    @PutMapping("/{id}")
    void book(@PathVariable(name = "id") UUID id, @RequestBody OrderCountDto countDto);


}
