--liquibase formatted sql

--changeset author:grigorii id:001
CREATE TABLE CUSTOMERS (
                           id SERIAL PRIMARY KEY,
                           name VARCHAR(255),
                           surname VARCHAR(255),
                           age INT,
                           phone_number VARCHAR(20)
);

CREATE TABLE ORDERS (
                        id SERIAL PRIMARY KEY,
                        date DATE,
                        customer_id INT,
                        product_name VARCHAR(255),
                        amount INT,
                        FOREIGN KEY (customer_id) REFERENCES CUSTOMERS(id)
);

CREATE TABLE PERSONS (
                         name VARCHAR(255),
                         surname VARCHAR(255),
                         age INT,
                         phone_number VARCHAR(20),
                         city_of_living VARCHAR(255),
                         PRIMARY KEY (name, surname, age)
);