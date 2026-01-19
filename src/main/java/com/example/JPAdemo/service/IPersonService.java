package com.example.JPAdemo.service;
import com.example.JPAdemo.model.Person;

import java.util.List;

public interface IPersonService {
    //metodo para traer todas las personas
    public List<Person> getPersons();

    //metodo para traer una persona en especifico
    public Person findPerson(Long id);

    //metodo para guardar personas
    public void savePerson(Person person);

    //metodo para eliminar personas
    public void deletePerson(Long id);

    //metodo para actualizar una persona
    public Person updatePerson(Long id, Person datosNuevos);

}
