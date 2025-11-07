package org.spring.hotels.exc;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class HotelCommonException extends RuntimeException {

    private Integer code;

    private String message;
}
