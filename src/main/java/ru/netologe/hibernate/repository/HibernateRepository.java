package ru.netologe.hibernate.repository;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import ru.netologe.hibernate.entity.Person;

import java.util.List;

@Repository
public class HibernateRepository {
    private EntityManager entityManager;

    public HibernateRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Person> getPersonsByCity(String city) {


        return  null;
    }


}
