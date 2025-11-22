package eventpower.service;

import java.util.List;

import eventpower.entity.Charger;
import eventpower.dto.ChargerRawDTO;

public interface HandleChargerData {

    /**
     * Muuntaa JSONista deserialisoidut DTO-objektit Charger-entiteeteiksi
     *
     * @param rawList lista ChargerRawDTO -objekteja
     * @return lista Charger-entiteettejä
     */
    List<Charger> convert(List<ChargerRawDTO> rawList);

    /**
     * Tallentaa ladatut Charger-entiteetit palvelun sisäiseen listaan
     *
     * @param chargers lista Charger-entiteettejä
     */
    void saveChargers(List<Charger> chargers);

    /**
     * Hakee tallennetut Charger-entiteetit
     *
     * @return lista Charger-entiteettejä
     */
    List<Charger> getSaved();
}
