package com.hagen10.services;

import java.util.List;

import com.hagen10.db.Person;
import com.hagen10.db.PersonDTO;

import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonService {

    @SuppressWarnings("null")
    public List<PersonDTO> getAllPeople() {
        return Person.find("typeId", 
                Sort.by("lastName"),
                5)
            .project(PersonDTO.class)
            .list();
    }

    public PersonDTO getPersonInfo(Integer personId) {
        return Person.find("id", personId)
                .project(PersonDTO.class)
                .firstResult();
    }
}