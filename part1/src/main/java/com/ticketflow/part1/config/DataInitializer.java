package com.ticketflow.part1.config;

import com.ticketflow.part1.model.Ticket;
import com.ticketflow.part1.model.TicketCategory;
import com.ticketflow.part1.model.TicketPriority;
import com.ticketflow.part1.model.TicketStatus;
import com.ticketflow.part1.repository.TicketRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedTickets(TicketRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            Ticket t1 = new Ticket();
            t1.setTitle("Email not syncing");
            t1.setDescription("Outlook inbox has not synced since yesterday.");
            t1.setCategory(TicketCategory.SOFTWARE);
            t1.setPriority(TicketPriority.HIGH);
            t1.setStatus(TicketStatus.OPEN);
            t1.setCreatedBy("user");

            Ticket t2 = new Ticket();
            t2.setTitle("Laptop battery issue");
            t2.setDescription("Battery drops from 80% to 20% in under one hour.");
            t2.setCategory(TicketCategory.HARDWARE);
            t2.setPriority(TicketPriority.MEDIUM);
            t2.setStatus(TicketStatus.OPEN);
            t2.setCreatedBy("user2");

            repository.save(t1);
            repository.save(t2);
        };
    }
}
