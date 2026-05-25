package com.rikkeiedu.ss8_ls2.repository;

import com.rikkeiedu.ss8_ls2.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlightRepository
        extends JpaRepository<
        Flight,
        Long> {

    Flight findByFlightNumber(
            String flightNumber
    );
}