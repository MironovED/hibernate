package ru.netologe.hibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Customers {
    /** Идентификатор сущности */
    @Id
    @GeneratedValue
    private int id;
    /** Имя */
    private String name;
    /** Фамилия */
    private String surname;
    /** Возраст */
    private int age;
    /** Номер телефона */
    private String phoneNumber;
}
