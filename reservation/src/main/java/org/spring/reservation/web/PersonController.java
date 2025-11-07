package org.spring.reservation.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.spring.reservation.dto.ErrorDetailDto;
import org.spring.reservation.dto.PersonDto;
import org.spring.reservation.service.PersonService;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/person")
public class PersonController {

    private final PersonService service;

    @PostMapping
    @Operation(summary = "create a new person", tags = {"create"},
    responses = {
            @ApiResponse(
                    description = "person created",
                    responseCode = "201",
                    content = @Content(schema = @Schema(implementation = PersonDto.class))
            ),
            @ApiResponse(
                    description = "username already registered",
                    responseCode = "400",
                    content = @Content(schema = @Schema(implementation = ErrorDetailDto.class))
            ),
            @ApiResponse(
                    description = "unknown error",
                    responseCode = "500",
                    content = @Content()
            )
    })
    public PersonDto create(@RequestBody PersonDto personDto) {
        return service.create(personDto);
    }

    @GetMapping
    @Operation(summary = "find person by login",  tags = {"find "})
    public PersonDto findByLogin(@RequestParam("login") String login) {
        return service.findByLogin(login);
    }
}
