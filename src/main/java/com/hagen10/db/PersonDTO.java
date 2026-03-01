package com.hagen10.db;

public class PersonDTO {

    public Integer id;
    public Integer typeId;
    public String firstName;
    public String lastName;

    public PersonDTO(Integer id, Integer typeId, String firstName, String lastName) {
        this.id = id;
        this.typeId = typeId;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}