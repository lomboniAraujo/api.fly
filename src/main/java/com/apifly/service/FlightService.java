package com.apifly.service;

import com.apifly.dto.FlightDTO;
import com.apifly.exception.ResourceNotFoundException;
import com.apifly.model.Flight;
import com.apifly.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    private FlightDTO toDTO(Flight f) {
        return FlightDTO.builder()
                .id(f.getId())
                .origin(f.getOrigin())
                .destination(f.getDestination())
                .departureTime(f.getDepartureTime())
                .price(f.getPrice())
                .build();
    }

    private Flight toEntity(FlightDTO dto) {
        return Flight.builder()
                .id(dto.getId())
                .origin(dto.getOrigin())
                .destination(dto.getDestination())
                .departureTime(dto.getDepartureTime())
                .price(dto.getPrice())
                .build();
    }

    public List<FlightDTO> findAll() {
        return repository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public FlightDTO findById(Long id) {
        return repository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + id));
    }

    public FlightDTO create(FlightDTO dto) {
        Flight saved = repository.save(toEntity(dto));
        return toDTO(saved);
    }

    public FlightDTO update(Long id, FlightDTO dto) {
        Flight existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + id));
        existing.setOrigin(dto.getOrigin());
        existing.setDestination(dto.getDestination());
        existing.setDepartureTime(dto.getDepartureTime());
        existing.setPrice(dto.getPrice());
        Flight updated = repository.save(existing);
        return toDTO(updated);
    }

    public void delete(Long id) {
        Flight existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + id));
        repository.delete(existing);
    }
}
