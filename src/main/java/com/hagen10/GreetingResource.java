package com.hagen10;

import java.util.List;

import com.hagen10.db.PersonDTO;
import com.hagen10.services.PersonService;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    private PersonService personService = new PersonService();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<PersonDTO> hello() {
        return personService.getAllPeople();
    }
}
