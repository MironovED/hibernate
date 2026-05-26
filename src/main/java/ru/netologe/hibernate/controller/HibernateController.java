package ru.netologe.hibernate.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netologe.hibernate.entity.Person;
import ru.netologe.hibernate.repository.HibernateRepository;

import java.util.List;

@RestController
public class HibernateController {
    private final HibernateRepository hibernateRepository;

    public HibernateController(HibernateRepository hibernateRepository) {
        this.hibernateRepository = hibernateRepository;
    }

    @GetMapping(value = "/persons/by-city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam("city") String city) {
        List<Person> persons = hibernateRepository.getPersonsByCity(city);
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }
}
