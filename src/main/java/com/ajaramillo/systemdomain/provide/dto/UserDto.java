package com.ajaramillo.systemdomain.provide.dto;

import java.time.LocalDateTime;

import org.springframework.validation.annotation.Validated;
import com.ajaramillo.systemdomain.business.model.User;
import com.ajaramillo.systemdomain.business.model.UserRole;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "User schema")
@Validated
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    @JsonProperty("id")
    private Long id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("email")
    private String email;
    @JsonProperty("role")
    private UserRole role;
    @JsonProperty("createdAt")
    private LocalDateTime createdAt;

    public static UserDto toDto(User input) {
        return UserDto.builder()
                .id(input.getId())
                .createdAt(input.getCreatedAt())
                .name(input.getName())
                .email(input.getEmail())
                .role(input.getRole())
                .build();
    }
}
