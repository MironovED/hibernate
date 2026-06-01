package ru.netologe.hibernate.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.netologe.hibernate.entity.Person;
import ru.netologe.hibernate.repository.HibernateRepository;

import java.util.List;

@RestController
public class HibernateController {
    private final HibernateRepository hibernateRepository;

    public HibernateController(HibernateRepository hibernateRepository) {
        this.hibernateRepository = hibernateRepository;
    }

    @GetMapping(value = "/persons/all")
    public ResponseEntity<List<Person>> getAllPersons() {
        var persons = hibernateRepository.findAll();
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }

    @PostMapping(value = "/persons/create")
    public void createPerson(@RequestBody Person person) {
        hibernateRepository.save(person);
    }

    @GetMapping(value = "/persons/city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam(name = "city") String city) {
        var person = hibernateRepository.findByCityOfLiving(city);
        return new ResponseEntity<>(person, HttpStatus.OK);
    }

    @GetMapping(value = "/persons/age")
    public ResponseEntity<List<Person>> getPersonsByAge(@RequestParam(name = "age") int age) {
        var person = hibernateRepository.findByPersonPKAgeLessThanOrderByPersonPKAgeAsc(age);
        return new ResponseEntity<>(person, HttpStatus.OK);
    }

    @GetMapping(value = "/persons")
    public ResponseEntity<Person> getPersonsByAge(
            @RequestParam(name = "name") String name,
            @RequestParam(name = "surname") String surname
    ) {
        var person = hibernateRepository.findByPersonPKNameAndPersonPKSurname(name, surname);
        return new ResponseEntity<>(person.get(), HttpStatus.OK);
    }
}
