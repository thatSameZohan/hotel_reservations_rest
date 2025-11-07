package org.spring.users.repository;

import org.spring.users.domain.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PersonRepository extends JpaRepository<PersonEntity, UUID> {

    PersonEntity findByLogin(String login);

    boolean existsByLogin(String login);
}
