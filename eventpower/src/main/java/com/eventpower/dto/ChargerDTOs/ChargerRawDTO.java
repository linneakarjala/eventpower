package com.eventpower.dto.ChargerDTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ChargerRawDTO {

    @JsonProperty("AddressInfo")
    private AddressInfo addressInfo;

    @JsonProperty("UsageTypeID")
    private Integer usageTypeID;

    @JsonProperty("UsageCost")
    private String usageCost;

    @JsonProperty("Connections")
    private List<ConnectionRawDTO> connections;

    public AddressInfo getAddressInfo() {
        return addressInfo;
    }

    public void setAddressInfo(AddressInfo addressInfo) {
        this.addressInfo = addressInfo;
    }

    public Integer getUsageTypeID() {
        return usageTypeID;
    }

    public void setUsageTypeID(Integer usageTypeID) {
        this.usageTypeID = usageTypeID;
    }

    public String getUsageCost() {
        return usageCost;
    }

    public void setUsageCost(String usageCost) {
        this.usageCost = usageCost;
    }

    public List<ConnectionRawDTO> getConnections() {
        return connections;
    }

    public void setConnections(List<ConnectionRawDTO> connections) {
        this.connections = connections;
    }
}

