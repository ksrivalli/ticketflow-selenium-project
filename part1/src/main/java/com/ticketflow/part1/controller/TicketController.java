package com.ticketflow.part1.controller;

import com.ticketflow.part1.dto.TicketForm;
import com.ticketflow.part1.model.Ticket;
import com.ticketflow.part1.model.TicketCategory;
import com.ticketflow.part1.model.TicketPriority;
import com.ticketflow.part1.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public String listTickets(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "5") int size,
                              Authentication authentication,
                              Model model) {
        Page<Ticket> ticketPage = ticketService.getTicketsForUser(authentication, page, size);
        model.addAttribute("ticketPage", ticketPage);
        model.addAttribute("username", authentication.getName());
        return "tickets/list";
    }

    @GetMapping("/{id}")
    public String viewTicket(@PathVariable Long id, Authentication authentication, Model model) {
        return ticketService.getAccessibleTicket(authentication, id)
            .map(ticket -> {
                model.addAttribute("ticket", ticket);
                return "tickets/detail";
            })
            .orElse("error/access-denied");
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("ticketForm", new TicketForm());
        model.addAttribute("categories", TicketCategory.values());
        model.addAttribute("priorities", TicketPriority.values());
        return "tickets/create";
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public String createTicket(@Valid @ModelAttribute("ticketForm") TicketForm form,
                               BindingResult result,
                               Authentication authentication,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", TicketCategory.values());
            model.addAttribute("priorities", TicketPriority.values());
            return "tickets/create";
        }

        ticketService.createTicket(form, authentication.getName());
        return "redirect:/tickets?created=true";
    }
}
