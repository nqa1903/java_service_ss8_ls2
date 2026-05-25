package com.rikkeiedu.ss8_ls2.repository;

import com.rikkeiedu.ss8_ls2.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository
        extends JpaRepository<
        Ticket,
        Long> {
}