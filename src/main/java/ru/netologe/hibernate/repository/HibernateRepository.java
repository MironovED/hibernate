package ru.netologe.hibernate.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.netologe.hibernate.entity.Person;

import java.util.List;

@Repository
public class HibernateRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public HibernateRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Person> getPersonsByCity(String paramCity) {
        String sqlQuery = "SELECT p FROM Person p WHERE p.cityOfLiving = :paramCity";
        var query = entityManager.createQuery(sqlQuery, Person.class);
        query.setParameter("paramCity", paramCity);
        List<Person> result = query.getResultList();
        return  result;
    }

    public List<String> getProductName(String name) {
        String sqlQuery = "SELECT o.productName FROM Orders o " +
                "JOIN o.customers c " +
                "WHERE lower(c.name) = lower(:name)";

        var query = entityManager.createQuery(sqlQuery, String.class);
        query.setParameter("name", name);
        List<String> result = query.getResultList();
        return  result;
    }
}
