package com.rikkeiedu.ss8_ls2.aspect;

import com.rikkeiedu.ss8_ls2.entity.*;
import com.rikkeiedu.ss8_ls2.repository.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.*;

@Aspect
@Component
public class CancelAspect {

    private final TicketRepository ticketRepo;

    private final FlightRepository flightRepo;

    public CancelAspect(
            TicketRepository ticketRepo,
            FlightRepository flightRepo
    ) {

        this.ticketRepo =
                ticketRepo;

        this.flightRepo =
                flightRepo;
    }

    @Before("""
execution(
* com.rikkeiedu.ss8_ls2.service
.TicketService.cancelTicket(..)
)
&& args(ticketId)
""")
    public void check(
            Long ticketId
    ) {

        Ticket ticket =
                ticketRepo
                        .findById(ticketId)
                        .orElseThrow();

        Flight flight =
                flightRepo
                        .findById(
                                ticket.getFlightId()
                        )
                        .orElseThrow();

        long hours =
                Duration.between(
                        LocalDateTime.now(),
                        flight.getDepartureTime()
                ).toHours();

        if (hours < 24) {

            throw new RuntimeException(
                    "Không được hủy vé sát giờ bay"
            );
        }
    }
}