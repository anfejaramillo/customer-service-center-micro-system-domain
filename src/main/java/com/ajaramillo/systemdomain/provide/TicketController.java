package com.ajaramillo.systemdomain.provide;

import org.springframework.web.bind.annotation.RestController;

import com.ajaramillo.systemdomain.business.MessageService;
import com.ajaramillo.systemdomain.business.TicketService;
import com.ajaramillo.systemdomain.provide.dto.MessageDto;
import com.ajaramillo.systemdomain.provide.dto.TicketDto;

import lombok.extern.log4j.Log4j2;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@Log4j2
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private MessageService messageService;

    @RequestMapping(value = "/v1/tickets", method = RequestMethod.GET)
    public ResponseEntity<List<TicketDto>> getTickets() {
        try {
            List<TicketDto> tickets = ticketService.getAllTickets();
            if (tickets != null)
                return ResponseEntity.status(200).body(tickets);
            else
                return ResponseEntity.status(200).body(null);
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/tickets/{id}", method = RequestMethod.GET)
    public ResponseEntity<TicketDto> getTicketById(@PathVariable("id") Long id) {
        try {
            TicketDto ticket = ticketService.getTicketById(id);
            if (ticket != null)
                return ResponseEntity.status(200).body(ticket);
            else
                return ResponseEntity.status(200).body(null);
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/tickets", method = RequestMethod.POST)
    public ResponseEntity<TicketDto> createTicket(
            @RequestBody @org.springframework.web.bind.annotation.RequestBody TicketDto ticketDto) {
        try {
            TicketDto result = ticketService.createTicket(ticketDto);
            return ResponseEntity.status(200).body(result);
        } catch (Exception e) {
            log.error("Error creating ticket", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/tickets/{id}/messages", method = RequestMethod.GET)
    public ResponseEntity<List<MessageDto>> getMessagesByTicketId(@PathVariable("id") Long id) {
        try {
            List<MessageDto> result = messageService.getMessagesByTicketId(id);
            if (result != null)
                return ResponseEntity.status(200).body(result);
            else
                return ResponseEntity.status(200).body(new ArrayList<MessageDto>());
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/tickets/{id}", method = RequestMethod.PUT)
    public ResponseEntity<TicketDto> getMessagesByTicketId(
            @RequestBody @org.springframework.web.bind.annotation.RequestBody TicketDto ticketDto) {
        try {
            TicketDto result = ticketService.updateTicket(ticketDto);
            return ResponseEntity.status(200).body(result);
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
