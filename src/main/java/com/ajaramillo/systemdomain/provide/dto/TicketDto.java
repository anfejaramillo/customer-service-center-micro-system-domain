package com.ajaramillo.systemdomain.provide.dto;

import java.time.LocalDateTime;

import org.springframework.validation.annotation.Validated;

import com.ajaramillo.systemdomain.business.model.Priority;
import com.ajaramillo.systemdomain.business.model.Ticket;
import com.ajaramillo.systemdomain.business.model.TicketStatus;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Ticket schema")
@Validated
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketDto {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("title")
    private String title;

    @JsonProperty("description")
    private String description;

    @JsonProperty("customerId")
    private Long customerId;

    @JsonProperty("assignedAgentId")
    private Long assignedAgentId;

    @JsonProperty("createdAt")
    private LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    private LocalDateTime updatedAt;

    @JsonProperty("status")
    private TicketStatus status;

    @JsonProperty("priority")
    private Priority priority;

    @JsonProperty("assignedAgentName")
    private String assignedAgentName;

    @JsonProperty("customerName")
    private String customerName;

    public static TicketDto toDto(Ticket input) {
        return TicketDto.builder()
                .id(input.getId())
                .description(input.getDescription())
                .createdAt(input.getCreatedAt())
                .updatedAt(input.getUpdatedAt())
                .assignedAgentId(input.getAssignedAgentUser().getId())
                .customerId(input.getCustomerUser().getId())
                .priority(input.getPriority())
                .status(input.getStatus())
                .title(input.getTitle())
                .assignedAgentName(input.getAssignedAgentUser().getName())
                .customerName(input.getCustomerUser().getName())
                .build();
    }
}