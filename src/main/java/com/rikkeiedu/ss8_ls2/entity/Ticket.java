package com.rikkeiedu.ss8_ls2.entity;

import jakarta.persistence.*;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )
    private Long id;

    private String passengerName;

    private Long flightId;

    private String status;

    public Long getId() {
        return id;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(
            String passengerName
    ) {
        this.passengerName =
                passengerName;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(
            Long flightId
    ) {
        this.flightId =
                flightId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status
    ) {
        this.status = status;
    }
}