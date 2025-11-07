package org.spring.reservation.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.spring.reservation.dto.HotelDto;
import org.spring.reservation.dto.OrderDto;
import org.spring.reservation.service.HotelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/hotel")
@RestController
public class HotelController {

    private final HotelService service;

    @GetMapping
    @Operation(summary = "get all hotels",responses = {
            @ApiResponse(
                    description = "all hotels received",
                    responseCode = "201",
                    content = @Content(array=@ArraySchema( schema = @Schema(implementation = OrderDto.class)))
            )
    })
    public List<HotelDto> getHotels() {
        return service.getHotels();
    }
}
