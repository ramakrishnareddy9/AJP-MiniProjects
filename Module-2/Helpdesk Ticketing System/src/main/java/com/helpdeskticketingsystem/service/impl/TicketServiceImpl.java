package com.helpdeskticketingsystem.service.impl;

import com.helpdeskticketingsystem.model.Priority;
import com.helpdeskticketingsystem.model.Ticket;
import com.helpdeskticketingsystem.model.TicketStatus;
import com.helpdeskticketingsystem.model.User;
import com.helpdeskticketingsystem.repository.TicketRepository;
import com.helpdeskticketingsystem.repository.UserRepository;
import com.helpdeskticketingsystem.service.TicketService;
import com.helpdeskticketingsystem.web.TicketForm;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Ticket createTicket(TicketForm form, String requesterEmail) {
        User createdBy = userRepository.findByEmailIgnoreCase(requesterEmail)
                .orElseThrow(() -> new EntityNotFoundException("Requester user not found for email: " + requesterEmail));

        Ticket ticket = new Ticket();
        applyFormValues(ticket, form);
        ticket.setCreatedBy(createdBy);

        return ticketRepository.save(ticket);
    }

    @Override
    @Transactional
    public Ticket updateTicket(Long ticketId, TicketForm form) {
        Ticket ticket = findById(ticketId);
        applyFormValues(ticket, form);
        return ticketRepository.save(ticket);
    }

    @Override
    @Transactional(readOnly = true)
    public Ticket findById(Long ticketId) {
        return ticketRepository.findById(ticketId)
                .orElseThrow(() -> new EntityNotFoundException("Ticket not found: " + ticketId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Ticket> searchTickets(String query,
                                      TicketStatus status,
                                      Priority priority,
                                      Long assignedToId,
                                      int page,
                                      int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Specification<Ticket> specification = (root, cq, cb) -> cb.conjunction();

        if (StringUtils.hasText(query)) {
            String likeTerm = "%" + query.toLowerCase() + "%";
            specification = specification.and((root, cq, cb) -> cb.or(
                    cb.like(cb.lower(root.get("title")), likeTerm),
                    cb.like(cb.lower(root.get("description")), likeTerm)
            ));
        }

        if (status != null) {
            specification = specification.and((root, cq, cb) -> cb.equal(root.get("status"), status));
        }

        if (priority != null) {
            specification = specification.and((root, cq, cb) -> cb.equal(root.get("priority"), priority));
        }

        if (assignedToId != null) {
            specification = specification.and((root, cq, cb) -> cb.equal(root.get("assignedTo").get("id"), assignedToId));
        }

        return ticketRepository.findAll(specification, pageable);
    }

    private void applyFormValues(Ticket ticket, TicketForm form) {
        ticket.setTitle(form.getTitle());
        ticket.setDescription(form.getDescription());
        ticket.setPriority(form.getPriority());
        ticket.setStatus(form.getStatus());

        if (form.getAssignedToId() == null) {
            ticket.setAssignedTo(null);
        } else {
            User assignedTo = userRepository.findById(form.getAssignedToId())
                    .orElseThrow(() -> new EntityNotFoundException("Assigned user not found: " + form.getAssignedToId()));
            ticket.setAssignedTo(assignedTo);
        }
    }
}
