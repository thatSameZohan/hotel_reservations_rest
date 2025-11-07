package org.spring.reservation.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.spring.reservation.client.UserClient;
import org.spring.reservation.dto.PersonDto;
import org.spring.reservation.service.PersonService;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class PersonServiceImpl implements PersonService {


    private final UserClient client;

    @Override
    public PersonDto create(PersonDto personDto) {
        log.info("trying to create person with login {}", personDto.getLogin());
        return client.save(personDto);
    }

    @Override
    public PersonDto findByLogin(String login) {
        return client.find(null, login);
    }
}
