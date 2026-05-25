package com.rikkeiedu.ss8_ls2.controller;

import com.rikkeiedu.ss8_ls2.dto.TicketRequestDTO;
import com.rikkeiedu.ss8_ls2.service.TicketService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        "/api/tickets"
)
public class TicketController {

    private final TicketService service;

    public TicketController(
            TicketService service
    ) {

        this.service =
                service;
    }

    @PostMapping("/book")
    public String book(
            @Valid
            @RequestBody
            TicketRequestDTO dto
    ) {

        return service.bookTicket(
                dto.getFlightNumber(),
                dto.getPassengerName()
        );
    }

    @PostMapping(
            "/cancel/{ticketId}"
    )
    public String cancel(
            @PathVariable
            Long ticketId
    ) {

        return service.cancelTicket(
                ticketId
        );
    }
}