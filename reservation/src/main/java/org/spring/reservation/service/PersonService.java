package org.spring.reservation.service;

import org.spring.reservation.dto.PersonDto;

public interface PersonService {

    PersonDto create(PersonDto personDto);

    PersonDto findByLogin(String login);

}
