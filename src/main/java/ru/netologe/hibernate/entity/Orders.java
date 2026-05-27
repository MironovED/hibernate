package ru.netologe.hibernate.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Orders {
    @Id
    @GeneratedValue
    private int id;
    /** Дата заказа */
    private Date date;
    /** Идентификатор клиента */
    @ManyToOne
    @JoinColumn(name = "customers_id", referencedColumnName = "id") //много заказов могут принадлежать одному клиенту
    private Customers customers;
    /** Название товара */
    private String productName;
    /** Стоимость */
    private int amount;
}
