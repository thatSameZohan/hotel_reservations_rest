package org.spring.orders.web;

import lombok.RequiredArgsConstructor;
import org.spring.orders.dto.OrderDto;
import org.spring.orders.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/order")
@RequiredArgsConstructor
@RestController
public class OrderController {

    private final OrderService service;

    @PostMapping
    public OrderDto save(@RequestBody OrderDto dto) {

        return service.save(dto);
    }

    @GetMapping("/{userId}")
    public List<OrderDto> findAll(@PathVariable(name="userId") UUID userId) {
        return service.findAll(userId);
    }
}
