package com.ajaramillo.systemdomain.business;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ajaramillo.systemdomain.business.model.Ticket;
import com.ajaramillo.systemdomain.business.model.User;
import com.ajaramillo.systemdomain.persistance.TicketRepository;
import com.ajaramillo.systemdomain.persistance.UserRepository;
import com.ajaramillo.systemdomain.provide.dto.TicketDto;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    public List<TicketDto> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        if (tickets != null) {
            List<TicketDto> ticketsInDto = new ArrayList<>();
            for (Ticket ticket : tickets) {
                ticketsInDto.add(TicketDto.toDto(ticket));
            }
            return ticketsInDto;
        } else {
            return new ArrayList<TicketDto>();
        }

    }

    public TicketDto getTicketById(Long id) {
        Optional<Ticket> result = ticketRepository.findById(id);
        if (result.isPresent())
            return TicketDto.toDto(result.get());
        else
            return null;
    }


    public TicketDto createTicket(TicketDto ticketDto) {
        User assignedAgentUser = userRepository.getReferenceById(ticketDto.getAssignedAgentId());
        User customerUser = userRepository.getReferenceById(ticketDto.getCustomerId());
        Ticket ticket = Ticket.builder()
                .assignedAgentUser(assignedAgentUser)
                .customerUser(customerUser)
                .description(ticketDto.getDescription())
                .priority(ticketDto.getPriority())
                .status(ticketDto.getStatus())
                .title(ticketDto.getTitle())
                .updatedAt(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();
        Ticket result = ticketRepository.save(ticket);
        return TicketDto.toDto(result);
    }

    public TicketDto updateTicket(TicketDto ticketDto){
        Optional<Ticket> result = ticketRepository.findById(ticketDto.getId());
        if(!result.isPresent())
            return null;
        Ticket original = result.get();
        original.setAssignedAgentUser(userRepository.getReferenceById(ticketDto.getAssignedAgentId()));
        original.setCustomerUser(userRepository.getReferenceById(ticketDto.getCustomerId()));
        original.setDescription(ticketDto.getDescription());
        original.setPriority(ticketDto.getPriority());
        original.setStatus(ticketDto.getStatus());
        original.setTitle(ticketDto.getTitle());
        original.setUpdatedAt(LocalDateTime.now());
        ticketRepository.save(original);
        return TicketDto.toDto(original);
    }
}
