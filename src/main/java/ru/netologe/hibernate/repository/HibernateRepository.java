package ru.netologe.hibernate.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netologe.hibernate.entity.Person;
import ru.netologe.hibernate.entity.PersonPK;

import java.util.List;
import java.util.Optional;


@Repository
public interface HibernateRepository extends JpaRepository<Person, PersonPK> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findByPersonPKAgeLessThanOrderByPersonPKAgeAsc(int age);

    Optional<Person> findByPersonPKNameAndPersonPKSurname(String name, String surname);
}
