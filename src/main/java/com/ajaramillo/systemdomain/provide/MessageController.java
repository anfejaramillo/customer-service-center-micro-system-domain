package com.ajaramillo.systemdomain.provide;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ajaramillo.systemdomain.business.MessageService;
import com.ajaramillo.systemdomain.provide.dto.MessageDto;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.extern.log4j.Log4j2;

@RestController
@Log4j2
public class MessageController {

    @Autowired
    private MessageService messageService;

    @RequestMapping(value = "/v1/messages/{id}", method = RequestMethod.GET)
    public ResponseEntity<MessageDto> getTicketById(@PathVariable("id") Long id) {
        try {
            MessageDto ticket = messageService.getMessageById(id);
            if (ticket != null)
                return ResponseEntity.status(200).body(ticket);
            else
                return ResponseEntity.status(200).body(null);
        } catch (Exception e) {
            log.error("Error retrieving tickets", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @RequestMapping(value = "/v1/messages", method = RequestMethod.POST)
    public ResponseEntity<MessageDto> createMessageForTicket(
            @RequestBody @org.springframework.web.bind.annotation.RequestBody MessageDto messageDto) {
        try {
            MessageDto result = messageService.createMessage(messageDto);
            return ResponseEntity.status(200).body(result);
        } catch (Exception e) {
            log.error("Error creating message", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
