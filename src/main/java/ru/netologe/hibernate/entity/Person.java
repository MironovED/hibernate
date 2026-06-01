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
    /** Первичный ключ, состоящий из имени, фамилии и возраста */
    @EmbeddedId
    private PersonPK personPK;
    /** Номер телефона */
    private String phone_number;
    /** Город проживания */
    private String cityOfLiving;

    @Override
    public String toString() {
        return "Person{" +
                "personPK=" + personPK +
                ", phone_number='" + phone_number + '\'' +
                ", cityOfLiving='" + cityOfLiving + '\'' +
                '}';
    }
}
