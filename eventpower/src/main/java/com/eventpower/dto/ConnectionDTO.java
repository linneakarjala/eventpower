package com.eventpower.dto;

public class ConnectionDTO {
    // attributes
    private String connectionType;
    private String level;
    private float powerKW;
    private String quantity;

    // default constructor (optional but recommended)
    public ConnectionDTO() {}

    // constructor
    public ConnectionDTO(String connectionType,
        String level,
        float powerKW,
        String quantity
    ) {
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
