package com.rikkeiedu.ss8_ls2.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Flight {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )
    private Long id;

    private String flightNumber;

    private LocalDateTime departureTime;

    private Integer availableSeats;

    public Long getId() {
        return id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(
            String flightNumber
    ) {
        this.flightNumber =
                flightNumber;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(
            LocalDateTime departureTime
    ) {
        this.departureTime =
                departureTime;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(
            Integer availableSeats
    ) {
        this.availableSeats =
                availableSeats;
    }
}