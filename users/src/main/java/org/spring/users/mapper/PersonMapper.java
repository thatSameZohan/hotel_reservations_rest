package org.spring.users.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.spring.users.domain.PersonEntity;
import org.spring.users.dto.PersonDto;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonDto toDto(PersonEntity entity);
    @Mapping(target = "blocked", constant = "false")
    PersonEntity toEntity(PersonDto dto);
}
