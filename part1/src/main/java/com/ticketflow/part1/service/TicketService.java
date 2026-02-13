package com.ticketflow.part1.service;

import com.ticketflow.part1.dto.TicketForm;
import com.ticketflow.part1.model.Ticket;
import com.ticketflow.part1.model.TicketStatus;
import com.ticketflow.part1.repository.TicketRepository;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket createTicket(TicketForm form, String username) {
        Ticket ticket = new Ticket();
        ticket.setTitle(form.getTitle().trim());
        ticket.setDescription(form.getDescription().trim());
        ticket.setCategory(form.getCategory());
        ticket.setPriority(form.getPriority());
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCreatedBy(username);
        return ticketRepository.save(ticket);
    }

    public Page<Ticket> getTicketsForUser(Authentication authentication, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        String username = authentication.getName();

        if (hasRole(authentication, "ROLE_ADMIN") || hasRole(authentication, "ROLE_AGENT")) {
            return ticketRepository.findAll(pageable);
        }
        return ticketRepository.findByCreatedBy(username, pageable);
    }

    public Optional<Ticket> getAccessibleTicket(Authentication authentication, Long ticketId) {
        return ticketRepository.findById(ticketId).filter(ticket -> {
            if (hasRole(authentication, "ROLE_ADMIN") || hasRole(authentication, "ROLE_AGENT")) {
                return true;
            }
            return ticket.getCreatedBy().equals(authentication.getName());
        });
    }

    private boolean hasRole(Authentication authentication, String role) {
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            if (role.equals(authority.getAuthority())) {
                return true;
            }
        }
        return false;
    }
}
