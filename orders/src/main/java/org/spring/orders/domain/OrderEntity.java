package org.spring.orders.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;
import org.spring.orders.dto.OrderDto;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Entity
@Table(name="orders")
public class OrderEntity {

    @Id
    @UuidGenerator
    private UUID id;

    private UUID userId;

    private UUID hotelId;

    private Integer count;

    @Enumerated(EnumType.STRING)
    private OrderDto.Status status;

    public enum Status {
        NEW,
        IN_PROGRESS,
        DONE,
        CANCELED
    }
}
