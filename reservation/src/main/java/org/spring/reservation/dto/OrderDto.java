package org.spring.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class OrderDto {
    private UUID id;

    private UUID userId;

    private UUID hotelId;

    private Integer count;

    private Status status;

    public enum Status {
        NEW,
        IN_PROGRESS,
        DONE,
        CANCELED
    }
}
