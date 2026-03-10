package com.ajaramillo.systemdomain.business;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ajaramillo.systemdomain.business.model.Message;
import com.ajaramillo.systemdomain.business.model.Ticket;
import com.ajaramillo.systemdomain.business.model.User;
import com.ajaramillo.systemdomain.persistance.MessageRespository;
import com.ajaramillo.systemdomain.persistance.TicketRepository;
import com.ajaramillo.systemdomain.persistance.UserRepository;
import com.ajaramillo.systemdomain.provide.dto.MessageDto;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class MessageService {

    @Autowired
    private MessageRespository messageRespository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TicketRepository ticketRepository;

    public List<MessageDto> getMessagesByTicketId(Long ticketId) {
        List<Message> result = messageRespository.findByTicketId(ticketId);
        if (result != null) {
            List<MessageDto> messageDtos = new ArrayList<MessageDto>();
            for (Message message : result) {
                messageDtos.add(MessageDto.toDto(message));
            }
            return messageDtos;
        } else
            return new ArrayList<MessageDto>();
    }

    public List<MessageDto> getMessagesByUserId(Long userId) {
        List<Message> result = messageRespository.findBySenderMessageUserId(userId);
        if (result != null) {
            List<MessageDto> messageDtos = new ArrayList<MessageDto>();
            for (Message message : result) {
                messageDtos.add(MessageDto.toDto(message));
            }
            return messageDtos;
        } else
            return new ArrayList<MessageDto>();
    }

    public MessageDto getMessageById(Long id) {
        Optional<Message> result = messageRespository.findById(id);
        if (result.isPresent())
            return MessageDto.toDto(result.get());
        else
            return null;
    }

    public MessageDto createMessage(MessageDto messageDto) {
        log.info(messageDto.getSenderId());
        User senderUser = userRepository.getReferenceById(messageDto.getSenderId());
        Ticket ticket = ticketRepository.getReferenceById(messageDto.getTicketId());
        Message message = Message.builder()
                .content(messageDto.getContent())
                .createdAt(LocalDateTime.now())
                .senderMessageUser(senderUser)
                .ticket(ticket)
                .build();
        Message result = messageRespository.save(message);
        return MessageDto.toDto(result);
    }

}
