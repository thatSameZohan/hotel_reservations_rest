package org.spring.hotels.web;

import org.spring.hotels.dto.ErrorDto;
import org.spring.hotels.exc.HotelCommonException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorController {

    @ExceptionHandler(HotelCommonException.class)
    public ResponseEntity<ErrorDto> handleHotelCommonException(HotelCommonException exc) {

        var errorDto = new ErrorDto(exc.getCode(), exc.getMessage());

        return ResponseEntity.status(400).body(errorDto);
    }
}
