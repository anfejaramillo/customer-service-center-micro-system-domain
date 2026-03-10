package com.ajaramillo.systemdomain.provide.dto;

import java.time.LocalDateTime;

import org.springframework.validation.annotation.Validated;

import com.ajaramillo.systemdomain.business.model.Message;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Message schema")
@Validated
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageDto {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("content")
    private String content;

    @JsonProperty("createdAt")
    private LocalDateTime createdAt;

    @JsonProperty("senderId")
    private Long senderId;

    @JsonProperty("ticketId")
    private Long ticketId;

    @JsonProperty("ticketTitle")
    private String ticketTitle;

    @JsonProperty("senderName")
    private String senderName;

    public static MessageDto toDto(Message input) {
        return MessageDto.builder()
                .id(input.getId())
                .content(input.getContent())
                .createdAt(input.getCreatedAt())
                .senderId(input.getSenderMessageUser().getId())
                .ticketId(input.getTicket().getId())
                .ticketTitle(input.getTicket().getTitle())
                .senderName(input.getSenderMessageUser().getName())
                .build();
    }
}
