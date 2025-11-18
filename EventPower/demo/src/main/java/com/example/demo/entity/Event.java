package com.example.demo.entity;

import javax.persistence.*;

/**
 * Example: how to define a JPA entity.
 * Entity class representing an Event in the database.
 */

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String location;
    // ...other fields, getters, setters...
}
