package com.helpdeskticketingsystem.service;

import com.helpdeskticketingsystem.model.Priority;
import com.helpdeskticketingsystem.model.Ticket;
import com.helpdeskticketingsystem.model.TicketStatus;
import com.helpdeskticketingsystem.web.TicketForm;
import org.springframework.data.domain.Page;

public interface TicketService {

    Ticket createTicket(TicketForm form, String requesterEmail);

    Ticket updateTicket(Long ticketId, TicketForm form);

    Ticket findById(Long ticketId);

    Page<Ticket> searchTickets(String query,
                               TicketStatus status,
                               Priority priority,
                               Long assignedToId,
                               int page,
                               int size);
}
