package com.eventpower.dto.ChargerDTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ConnectionRawDTO {

    @JsonProperty("ConnectionTypeID")
    private Integer connectionTypeID;

    @JsonProperty("LevelID")
    private Integer levelID;

    @JsonProperty("PowerKW")
    private Double powerKW;

    @JsonProperty("Quantity")
    private String quantity;

    public Integer getConnectionTypeID() {
        return connectionTypeID;
    }

    public void setConnectionTypeID(Integer connectionTypeID) {
        this.connectionTypeID = connectionTypeID;
    }

    public Integer getLevelID() {
        return levelID;
    }

    public void setLevelID(Integer levelID) {
        this.levelID = levelID;
    }

    public Double getPowerKW() {
        return powerKW;
    }

    public void setPowerKW(Double powerKW) {
        this.powerKW = powerKW;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }
}

