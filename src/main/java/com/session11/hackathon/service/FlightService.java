package com.session11.hackathon.service;

import com.session11.hackathon.model.Flight;
import com.session11.hackathon.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {
    @Autowired
    private FlightRepository repository;

    public List<Flight> search(String keyword) {
        return repository.findAll().stream()
                .filter(f -> keyword == null || keyword.isEmpty() ||
                        f.getFlightNumber().toLowerCase().contains(keyword.toLowerCase()) ||
                        f.getDestination().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public List<Flight> findAll() {
        return repository.findAll();
    }

    public void save(Flight flight) {
        repository.save(flight);
    }

    public Flight findById(Long id) {
        return repository.findById(id);
    }

    public void update(Flight flight) {
        repository.update(flight);
    }

    public void delete(Long id) {
        repository.delete(id);
    }
}

