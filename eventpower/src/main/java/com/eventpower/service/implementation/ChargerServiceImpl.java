package com.eventpower.service.implementation;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.ConnectionDTO;
import com.eventpower.dto.EventDTO;
import com.eventpower.entity.Charger;
import com.eventpower.service.ChargerMapper;
import com.eventpower.entity.Connection;
import com.eventpower.entity.Event;
import com.eventpower.repository.ChargerRepository;
import com.eventpower.service.ChargerService;
import com.eventpower.service.EventService;
import com.eventpower.utils.ApiClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChargerServiceImpl implements ChargerService {

    private final ChargerRepository chargerRepository;
    private final EventService eventService;
    private final ApiClient apiClient;
    private final HandleChargerData chargerDataHandler;

    @Value("${openchargemap.api.key:}")
    private String apiKey;

    @Autowired
    public ChargerServiceImpl(ChargerRepository chargerRepository, EventService eventService, ApiClient apiClient) {
        this.chargerRepository = chargerRepository;
        this.eventService = eventService;
        this.apiClient = apiClient;
        this.chargerDataHandler = new HandleChargerData();
    }

    @Override
    public List<ChargerDTO> getAllChargers() {
        List<Charger> chargers = (List<Charger>) chargerRepository.findAll();
        return chargers.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ChargerDTO> getChargerById(Long id) {
        return chargerRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    public ChargerDTO saveCharger(ChargerDTO chargerDTO) {
        Charger charger = convertToEntity(chargerDTO);
        Charger savedCharger = chargerRepository.save(charger);
        return convertToDTO(savedCharger);
    }

    @Override
    public void deleteCharger(Long id) {
        chargerRepository.deleteById(id);
    }

    @Override
    public List<ChargerDTO> fetchChargersFromOpenChargeMap(Long eventId) {

        Optional<EventDTO> eventOpt = eventService.getEventById(eventId);

        if (eventOpt.isEmpty()) {
            throw new RuntimeException("Event not found with id: " + eventId);
        }

        EventDTO event = eventOpt.get();

        String url = "https://api.openchargemap.io/v3/poi/?output=json" +
                "&countrycode=FI" +
                "&maxresults=10" +
                "&key=" + apiKey +
                "&latitude=" + event.getLatitude() +
                "&longitude=" + event.getLongitude() +
                "&distanceunit=km" +
                "&distance=0.5" +
                "&levelid=" +
                "&compact=false";


        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse chargers
        List<Charger> chargers = chargerDataHandler.parseChargerData(jsonResponse);

        System.out.println("Parsed " + chargers.size() + " chargers from OpenChargeMap");

        // Save all chargers directly to database
        List<Charger> savedChargers = new ArrayList<>();
        for (Charger charger : chargers) {
            Charger saved = chargerRepository.save(charger);
            savedChargers.add(saved);
        }

        System.out.println("Saved " + savedChargers.size() + " chargers to database");

        // Convert to DTOs and return
        ChargerMapper chargerMapper = new ChargerMapper();
        return savedChargers.stream()
                .map(chargerMapper)
                .collect(Collectors.toList());
    }

    @Override
    public List<ChargerDTO> fetchChargersByDistance(Long eventId, Float distance) {

        Optional<EventDTO> eventOpt = eventService.getEventById(eventId);

        if (eventOpt.isEmpty()) {
            throw new RuntimeException("Event not found with id: " + eventId);
        }

        EventDTO event = eventOpt.get();

        String url = "https://api.openchargemap.io/v3/poi/?output=json" +
                "&countrycode=FI" +
                "&maxresults=10" +
                "&key=" + apiKey +
                "&latitude=" + event.getLatitude() +
                "&longitude=" + event.getLongitude() +
                "&distanceunit=km" +
                "&distance=" + distance +
                "&levelid=" +
                "&compact=false";


        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse chargers
        List<Charger> chargers = chargerDataHandler.parseChargerData(jsonResponse);

        System.out.println("Parsed " + chargers.size() + " chargers from OpenChargeMap");

        // Save all chargers directly to database
        List<Charger> savedChargers = new ArrayList<>();
        for (Charger charger : chargers) {
            Charger saved = chargerRepository.save(charger);
            savedChargers.add(saved);
        }

        System.out.println("Saved " + savedChargers.size() + " chargers to database");

        // Convert to DTOs and return
        ChargerMapper chargerMapper = new ChargerMapper();
        return savedChargers.stream()
                .map(chargerMapper)
                .collect(Collectors.toList());
    }

    // Convert ChargerDTO to Charger entity
    private Charger convertToEntity(ChargerDTO dto) {
        Charger charger = new Charger();
        charger.setTitle(dto.getTitle());
        charger.setAddress(dto.getAddress());
        charger.setTown(dto.getTown());
        charger.setPostcode(dto.getPostcode());
        charger.setCountry(dto.getCountry());
        charger.setUsageType(dto.getUsageType());
        charger.setUsageCost(dto.getUsageCost());
        List<Connection> connections = dto.getConnections().stream()
                .map(this::convertConnectionToEntity)
                .collect(Collectors.toList());
        charger.setConnections(connections);
        charger.setLocation(dto.getLongitude(), dto.getLatitude());
        charger.setDistanceFromEvent(dto.getDistanceFromEvent());
        return charger;
    }

    // Convert Charger entity to ChargerDTO
    private ChargerDTO convertToDTO(Charger entity) {

        List<ConnectionDTO> connectionDTOs = entity.getConnections().stream()
                .map(this::convertConnectionToDTO)
                .collect(Collectors.toList());

        return new ChargerDTO(
            entity.getTitle(),
            entity.getAddress(),
            entity.getTown(),
            entity.getPostcode(),
            entity.getCountry(),
            entity.getUsageType(),
            entity.getUsageCost(),
            connectionDTOs,
            entity.getLongitude(),
            entity.getLatitude(),
            entity.getDistanceFromEvent()
        );
    }

    private Connection convertConnectionToEntity(ConnectionDTO dto) {
        return new Connection(
                dto.getConnectionType(),
                dto.getLevel(),
                dto.getPowerKW(),
                dto.getQuantity()
        );
    }

    private ConnectionDTO convertConnectionToDTO(Connection entity) {
        return new ConnectionDTO(
                entity.getConnectionType(),
                entity.getLevel(),
                entity.getPowerKW(),
                entity.getQuantity()
        );
    }
}