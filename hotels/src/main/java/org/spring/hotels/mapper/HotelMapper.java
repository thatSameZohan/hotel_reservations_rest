package org.spring.hotels.mapper;

import org.mapstruct.Mapper;
import org.spring.hotels.domain.HotelEntity;
import org.spring.hotels.dto.HotelDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    HotelDto toDto(HotelEntity entity);

    HotelEntity toEntity(HotelDto dto);

    List<HotelDto> toDtos(List<HotelEntity> entities);
}
