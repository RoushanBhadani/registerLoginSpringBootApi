package com.registerloginsystem.registerandlogin.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.registerloginsystem.registerandlogin.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class NotificationDto {
    private Long id;

    @NotBlank(message = "Subject is required")
    private String subject;
    @NotBlank(message = "Recipient is required")
    private String recipient;

    private String body;
    private NotificationType type;

    private final LocalDateTime createdAt = LocalDateTime.now();
}
