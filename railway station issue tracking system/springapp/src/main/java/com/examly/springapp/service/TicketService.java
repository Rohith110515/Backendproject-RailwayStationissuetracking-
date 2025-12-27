package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.repository.TicketRepo;

@Service
public class TicketService {

    private final TicketRepo repo;

    public TicketService(TicketRepo repo) {
        this.repo = repo;
    }

    public Ticket createTicket(Ticket ticket) {
        return repo.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return repo.findAll();
    }

    public Ticket getTicketById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Ticket updateTicket(Long id, Ticket ticket) {
        ticket.setTicketId(id);
        return repo.save(ticket);
    }
}
