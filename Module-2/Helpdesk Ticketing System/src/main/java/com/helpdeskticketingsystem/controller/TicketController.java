package com.helpdeskticketingsystem.controller;

import com.helpdeskticketingsystem.model.Priority;
import com.helpdeskticketingsystem.model.Ticket;
import com.helpdeskticketingsystem.model.TicketStatus;
import com.helpdeskticketingsystem.service.TicketService;
import com.helpdeskticketingsystem.service.UserService;
import com.helpdeskticketingsystem.web.TicketForm;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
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
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;
    private final UserService userService;

    public TicketController(TicketService ticketService, UserService userService) {
        this.ticketService = ticketService;
        this.userService = userService;
    }

    @GetMapping
    public String listTickets(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(required = false) String query,
                              @RequestParam(required = false) TicketStatus status,
                              @RequestParam(required = false) Priority priority,
                              @RequestParam(required = false) Long assignedToId,
                              Model model) {
        Page<Ticket> ticketPage = ticketService.searchTickets(query, status, priority, assignedToId, page, size);

        model.addAttribute("ticketPage", ticketPage);
        model.addAttribute("query", query);
        model.addAttribute("status", status);
        model.addAttribute("priority", priority);
        model.addAttribute("assignedToId", assignedToId);
        model.addAttribute("statuses", TicketStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("users", userService.findAllUsers());
        return "tickets/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        TicketForm form = new TicketForm();
        form.setStatus(TicketStatus.OPEN);
        form.setPriority(Priority.MEDIUM);

        model.addAttribute("ticketForm", form);
        model.addAttribute("isEdit", false);
        addFormLookups(model);
        return "tickets/form";
    }

    @PostMapping
    public String createTicket(@Valid @ModelAttribute("ticketForm") TicketForm form,
                               BindingResult bindingResult,
                               Authentication authentication,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            addFormLookups(model);
            return "tickets/form";
        }

        ticketService.createTicket(form, authentication.getName());
        return "redirect:/tickets";
    }

    @GetMapping("/{ticketId}/edit")
    public String showEditForm(@PathVariable Long ticketId, Model model) {
        Ticket ticket;
        try {
            ticket = ticketService.findById(ticketId);
        } catch (EntityNotFoundException ex) {
            throw new ResponseStatusException(NOT_FOUND, ex.getMessage(), ex);
        }

        TicketForm form = new TicketForm();
        form.setTitle(ticket.getTitle());
        form.setDescription(ticket.getDescription());
        form.setPriority(ticket.getPriority());
        form.setStatus(ticket.getStatus());
        if (ticket.getAssignedTo() != null) {
            form.setAssignedToId(ticket.getAssignedTo().getId());
        }

        model.addAttribute("ticketId", ticket.getId());
        model.addAttribute("ticketForm", form);
        model.addAttribute("isEdit", true);
        addFormLookups(model);
        return "tickets/form";
    }

    @PostMapping("/{ticketId}")
    public String updateTicket(@PathVariable Long ticketId,
                               @Valid @ModelAttribute("ticketForm") TicketForm form,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("ticketId", ticketId);
            model.addAttribute("isEdit", true);
            addFormLookups(model);
            return "tickets/form";
        }

        ticketService.updateTicket(ticketId, form);
        return "redirect:/tickets";
    }

    @GetMapping("/{ticketId}")
    public String viewTicketDetail(@PathVariable Long ticketId, Model model) {
        Ticket ticket;
        try {
            ticket = ticketService.findById(ticketId);
        } catch (EntityNotFoundException ex) {
            throw new ResponseStatusException(NOT_FOUND, ex.getMessage(), ex);
        }

        model.addAttribute("ticket", ticket);
        return "tickets/detail";
    }

    private void addFormLookups(Model model) {
        model.addAttribute("statuses", TicketStatus.values());
        model.addAttribute("priorities", Priority.values());
        model.addAttribute("users", userService.findAllUsers());
    }
}
