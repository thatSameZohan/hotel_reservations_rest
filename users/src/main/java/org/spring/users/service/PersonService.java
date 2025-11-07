package org.spring.users.service;

import org.spring.users.dto.PersonDto;

import java.util.UUID;

public interface PersonService {

    PersonDto save(PersonDto dto);

    PersonDto findById(UUID id);

    PersonDto findByLogin(String login);
}
