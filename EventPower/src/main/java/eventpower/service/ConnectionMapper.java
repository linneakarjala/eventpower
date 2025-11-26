package eventpower.service;

import eventpower.dto.ConnectionDTO;
import eventpower.entity.Connection;

@Service
public class ConnectionMapper implements Function<Connection, ConnectionDTO> {
    @Override
    public ConnectionDTO apply(Connection connection) {
        return new ConnectionDTO(
            connection.getConnectionType(),
            connection.getLevel(),
            connection.getPowerKW(),
            connection.getQuantity());
    }
}
