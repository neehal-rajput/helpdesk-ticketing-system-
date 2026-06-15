package com.wip.helpdesk_ticketing_system.sevice;

import java.util.List;

import com.wip.helpdesk_ticketing_system.entity.Ticket;



public interface TicketService {


Ticket createTicket(Ticket ticket);

List<Ticket> getAllTickets();

Ticket getTicketById(Long id);

Ticket updateTicket(Long id, Ticket ticket);

void deleteTicket(Long id);


}
