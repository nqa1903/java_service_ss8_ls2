package com.rikkeiedu.ss8_ls2.service;

import com.rikkeiedu.ss8_ls2.entity.*;
import com.rikkeiedu.ss8_ls2.repository.*;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    private final FlightRepository flightRepo;

    private final TicketRepository ticketRepo;

    public TicketService(
            FlightRepository flightRepo,
            TicketRepository ticketRepo
    ) {

        this.flightRepo =
                flightRepo;

        this.ticketRepo =
                ticketRepo;
    }

    public String bookTicket(
            String flightNumber,
            String passengerName
    ) {

        Flight flight =
                flightRepo
                        .findByFlightNumber(
                                flightNumber
                        );

        if (flight == null) {

            throw new RuntimeException(
                    "Không tìm thấy chuyến bay"
            );
        }

        if (
                flight.getAvailableSeats()
                        <= 0
        ) {

            throw new RuntimeException(
                    "Hết vé"
            );
        }

        Ticket ticket =
                new Ticket();

        ticket.setPassengerName(
                passengerName
        );

        ticket.setFlightId(
                flight.getId()
        );

        ticket.setStatus(
                "BOOKED"
        );

        ticketRepo.save(ticket);

        return "Đặt vé thành công";
    }

    public String cancelTicket(
            Long ticketId
    ) {

        Ticket ticket =
                ticketRepo
                        .findById(ticketId)
                        .orElseThrow();

        ticket.setStatus(
                "CANCELED"
        );

        ticketRepo.save(ticket);

        return "Đã hủy vé";
    }
}