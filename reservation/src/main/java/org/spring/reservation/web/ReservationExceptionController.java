package org.spring.reservation.web;

import org.spring.reservation.dto.ErrorDetailDto;
import org.spring.reservation.exc.CommonException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ReservationExceptionController {

    @ExceptionHandler(CommonException.class)
    public ResponseEntity<ErrorDetailDto> handleCommonException(CommonException exc) {
        return ResponseEntity.status(400).body(exc.getDetailDto());
    }
}
