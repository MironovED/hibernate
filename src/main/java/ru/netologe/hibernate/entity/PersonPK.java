package ru.netologe.hibernate.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;

/**
 * Составной первичный ключ для Person
 */
@AllArgsConstructor
@Setter
@Getter
@Embeddable
public class PersonPK implements Serializable {
    /** Имя */
    private String name;
    /** Фамилия */
    private String surname;
    /** Возраст */
    private int age;

    public PersonPK() {}

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, age);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PersonPK person = (PersonPK) obj;
        return name.equals(person.name) && surname.equals(person.surname) && age == person.age;
    }

    @Override
    public String toString() {
        return "PersonPK{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                '}';
    }
}
