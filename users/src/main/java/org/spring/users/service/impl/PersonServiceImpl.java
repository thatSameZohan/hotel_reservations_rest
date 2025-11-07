package org.spring.users.service.impl;

import lombok.RequiredArgsConstructor;
import org.spring.users.dto.PersonDto;
import org.spring.users.exc.UserCommonException;
import org.spring.users.mapper.PersonMapper;
import org.spring.users.repository.PersonRepository;
import org.spring.users.service.PersonService;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository repo;
    private final PersonMapper mapper;

    @Override
    public PersonDto save(PersonDto dto) {

        var entity = mapper.toEntity(dto);

        if (repo.existsByLogin(entity.getLogin())) {
            throw new UserCommonException( 808101, "user already exist");
        }

        var result = repo.save(entity);

        return mapper.toDto(result);
    }

    @Override
    public PersonDto findById(UUID id) {

        var result = repo.findById(id).orElseThrow();

        return mapper.toDto(result);
    }

    @Override
    public PersonDto findByLogin(String login) {

        if (!repo.existsByLogin(login)) {
            throw new UserCommonException( 808102, "user not exist");
        }

        return mapper.toDto(repo.findByLogin(login));
    }
}
