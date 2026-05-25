package com.rikkeiedu.ss8_ls2.dto;

import jakarta.validation.constraints.NotBlank;

public class TicketRequestDTO {

    private String flightNumber;

    @NotBlank(
            message =
                    "Tên không được để trống"
    )
    private String passengerName;

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(
            String flightNumber
    ) {
        this.flightNumber =
                flightNumber;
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
}