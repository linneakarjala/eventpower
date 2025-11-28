package com.eventpower.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Connection {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;


    private String connectionType;
    private String level;
    private float powerKW;
    private String quantity;

    // default constructor (optional but recommended)
    public Connection() {}

    // constructor
    public Connection(String connectionType, String level, float powerKW, String quantity) {

        this.connectionType = connectionType;
        this.level = level;
        this.powerKW = powerKW;

        if ("null".equals(quantity)) {
            this.quantity = "1";
        } else {
            this.quantity = quantity;
        }
    }

    // getters
    public String getConnectionType() { return connectionType; }
    public String getLevel() { return level; }
    public float getPowerKW() { return powerKW; }
    public String getQuantity() { return quantity; }

}
