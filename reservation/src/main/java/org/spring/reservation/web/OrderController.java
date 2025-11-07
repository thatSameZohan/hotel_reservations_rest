package org.spring.reservation.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.spring.reservation.dto.OrderDto;
import org.spring.reservation.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/order")
@RequiredArgsConstructor
@RestController
public class OrderController {

    private final OrderService service;

    @PostMapping
    @Operation(summary = "create a new order",responses = {
            @ApiResponse(
                    description = "Order is created",
                    responseCode = "201",
                    content = @Content(schema = @Schema(implementation = OrderDto.class))
            )
    })
    public OrderDto save(@RequestBody OrderDto dto) {

         return service.createOrder(dto);
    }
}