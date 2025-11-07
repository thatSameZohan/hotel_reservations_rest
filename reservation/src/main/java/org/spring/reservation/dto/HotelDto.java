package org.spring.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class HotelDto {

    private UUID id;

    private String name;

    private Integer count;
}
