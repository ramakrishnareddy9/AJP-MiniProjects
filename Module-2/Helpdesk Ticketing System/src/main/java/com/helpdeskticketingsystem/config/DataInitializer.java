package com.helpdeskticketingsystem.config;

import com.helpdeskticketingsystem.model.Priority;
import com.helpdeskticketingsystem.model.Ticket;
import com.helpdeskticketingsystem.model.TicketStatus;
import com.helpdeskticketingsystem.model.User;
import com.helpdeskticketingsystem.model.UserRole;
import com.helpdeskticketingsystem.repository.TicketRepository;
import com.helpdeskticketingsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seedData(UserRepository userRepository, TicketRepository ticketRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User("System Admin", "admin@helpdesk.local", UserRole.ADMIN));
                userRepository.save(new User("Support Agent - John", "john.agent@helpdesk.local", UserRole.AGENT));
                userRepository.save(new User("Support Agent - Sarah", "sarah.agent@helpdesk.local", UserRole.AGENT));
                userRepository.save(new User("Requester User", "requester@helpdesk.local", UserRole.REQUESTER));
                userRepository.save(new User("Another Requester", "another.requester@helpdesk.local", UserRole.REQUESTER));
            }

            if (ticketRepository.count() == 0) {
                User requester1 = userRepository.findByEmailIgnoreCase("requester@helpdesk.local").orElse(null);
                User requester2 = userRepository.findByEmailIgnoreCase("another.requester@helpdesk.local").orElse(null);
                User agent1 = userRepository.findByEmailIgnoreCase("john.agent@helpdesk.local").orElse(null);
                User agent2 = userRepository.findByEmailIgnoreCase("sarah.agent@helpdesk.local").orElse(null);

                if (requester1 != null && agent1 != null) {
                    Ticket ticket1 = new Ticket();
                    ticket1.setTitle("Cannot access internal portal");
                    ticket1.setDescription("User is unable to sign in to the company portal after password reset. Getting authentication error.");
                    ticket1.setPriority(Priority.HIGH);
                    ticket1.setStatus(TicketStatus.OPEN);
                    ticket1.setCreatedBy(requester1);
                    ticket1.setAssignedTo(agent1);
                    ticketRepository.save(ticket1);

                    Ticket ticket2 = new Ticket();
                    ticket2.setTitle("Email synchronization issue");
                    ticket2.setDescription("Emails are not syncing between Outlook and the mobile device. Last sync was 3 days ago.");
                    ticket2.setPriority(Priority.MEDIUM);
                    ticket2.setStatus(TicketStatus.IN_PROGRESS);
                    ticket2.setCreatedBy(requester1);
                    ticket2.setAssignedTo(agent2);
                    ticketRepository.save(ticket2);

                    Ticket ticket3 = new Ticket();
                    ticket3.setTitle("Printer not responding");
                    ticket3.setDescription("Network printer on 3rd floor is not accepting print jobs. Error code 0x80070032.");
                    ticket3.setPriority(Priority.MEDIUM);
                    ticket3.setStatus(TicketStatus.RESOLVED);
                    ticket3.setCreatedBy(requester1);
                    ticket3.setAssignedTo(agent1);
                    ticketRepository.save(ticket3);
                }

                if (requester2 != null && agent2 != null) {
                    Ticket ticket4 = new Ticket();
                    ticket4.setTitle("VPN connection timeout");
                    ticket4.setDescription("VPN client keeps disconnecting after 5 minutes of use. Needs immediate attention for remote work.");
                    ticket4.setPriority(Priority.CRITICAL);
                    ticket4.setStatus(TicketStatus.OPEN);
                    ticket4.setCreatedBy(requester2);
                    ticket4.setAssignedTo(agent2);
                    ticketRepository.save(ticket4);

                    Ticket ticket5 = new Ticket();
                    ticket5.setTitle("Monitor display flickering");
                    ticket5.setDescription("Dual monitor setup - left monitor occasionally flickers. Might be cable issue.");
                    ticket5.setPriority(Priority.LOW);
                    ticket5.setStatus(TicketStatus.OPEN);
                    ticket5.setCreatedBy(requester2);
                    ticket5.setAssignedTo(null);
                    ticketRepository.save(ticket5);

                    Ticket ticket6 = new Ticket();
                    ticket6.setTitle("Software license renewal");
                    ticket6.setDescription("Annual software license for Adobe Creative Suite needs renewal. License expires on 2026-05-15.");
                    ticket6.setPriority(Priority.HIGH);
                    ticket6.setStatus(TicketStatus.CLOSED);
                    ticket6.setCreatedBy(requester2);
                    ticket6.setAssignedTo(agent1);
                    ticketRepository.save(ticket6);
                }
            }
        };
    }
}
