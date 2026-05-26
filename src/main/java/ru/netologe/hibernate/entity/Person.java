package ru.netologe.hibernate.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
@Entity
public class Person {
    /** Первичный ключ */
    @EmbeddedId
    private PersonPK personPK;
    /** Имя */
    private String name;
    /** Фамилия */
    private String surname;
    /** Возраст */
    private int age;
    /** Номер телефона */
    private String phone_number;
    /** Город проживания */
    private String cityOfLiving;

    public Person() {}
}
