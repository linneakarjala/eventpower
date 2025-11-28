package com.eventpower.service;

import com.eventpower.dto.ConnectionDTO;
import com.eventpower.entity.Connection;
import java.util.function.Function;

public class ConnectionMapper implements Function<Connection, ConnectionDTO> {
    
    public ConnectionDTO apply(Connection connection) {
        return new ConnectionDTO(
            connection.getConnectionType(),
            connection.getLevel(),
            connection.getPowerKW(),
            connection.getQuantity());
    }
}


