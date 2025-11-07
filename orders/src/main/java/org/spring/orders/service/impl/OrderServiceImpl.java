package org.spring.orders.service.impl;

import lombok.RequiredArgsConstructor;
import org.spring.orders.dto.OrderDto;
import org.spring.orders.mapper.OrderMapper;
import org.spring.orders.repository.OrderRepository;
import org.spring.orders.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repo;
    private final OrderMapper mapper;

    @Override
    public OrderDto save(OrderDto dto) {
        var entity = mapper.toEntity(dto);
        var result = repo.save(entity);
        return mapper.toDto(result);
    }

    @Override
    public List<OrderDto> findAll(UUID userId) {
        return mapper.toDtos(repo.findAllByUserId(userId));
    }
}
