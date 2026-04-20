package com.session11.hackathon.repository;

import com.session11.hackathon.model.Flight;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class FlightRepository {
    private final Map<Long, Flight> db = new HashMap<>();
    private Long idCounter = 1L;

    public FlightRepository() {
        save(new Flight(null, "VJ-123", "Hà Nội", LocalDateTime.now().plusDays(2).withSecond(0).withNano(0), 250.0, null));
        save(new Flight(null, "NV-456", "TP. Hồ Chí Minh", LocalDateTime.now().plusDays(3).withSecond(0).withNano(0), 320.0, null));
        save(new Flight(null, "BL-789", "Đà Nẵng", LocalDateTime.now().plusDays(5).withSecond(0).withNano(0), 180.0, null));
    }

    public List<Flight> findAll() {
        return new ArrayList<>(db.values());
    }

    public void save(Flight flight) {
        flight.setId(idCounter++);
        db.put(flight.getId(), flight);
    }

    public Flight findById(Long id) {
        return db.get(id);
    }

    public void update(Flight flight) {
        db.put(flight.getId(), flight);
    }

    public void delete(Long id) {
        db.remove(id);
    }
}


