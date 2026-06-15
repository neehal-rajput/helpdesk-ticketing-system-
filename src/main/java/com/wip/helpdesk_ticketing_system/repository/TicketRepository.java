package com.wip.helpdesk_ticketing_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wip.helpdesk_ticketing_system.entity.Ticket;
import com.wip.helpdesk_ticketing_system.enums.Priority;
import com.wip.helpdesk_ticketing_system.enums.Status;


@Repository
public interface TicketRepository
extends JpaRepository<Ticket, Long> {


List<Ticket> findByStatus(Status status);

List<Ticket> findByPriority(Priority priority);


}
