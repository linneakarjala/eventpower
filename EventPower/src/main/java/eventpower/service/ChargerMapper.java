package eventpower.service;

import eventpower.dto.ChargerDTO;
import eventpower.entity.Charger;
import eventpower.service.ConnectionMapper;

@Service
public class ChargerMapper implements Function<Charger, ChargerDTO> {
    @Override
    public ChargerDTO apply(Charger charger) {
        return new ChargerDTO(
            charger.getTitle(),
            charger.getAddress(),
            charger.getTown(),
            charger.getPostcode(),
            charger.getCountry(),
            charger.getUsageType(),
            charger.getUsageCost(),
            charger.getConnections().stream().map(ConnectionMapper),
            charger.getLongitude(),
            charger.getLatitude(),
            charger.getDistanceFromEvent());
    }
}
