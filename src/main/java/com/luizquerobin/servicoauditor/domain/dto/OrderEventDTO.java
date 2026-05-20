package com.luizquerobin.servicoauditor.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEventDTO {

    private String zipCode;

    private Long customerId;

    private List<OrderItemDTO> orderItems;

    private String origin;

    private LocalDateTime occurredAt;
}