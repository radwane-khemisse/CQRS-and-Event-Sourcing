package net.redone.event_sourcing.command.dtos;

public record AddNewAccountRequestDTO(
        String currency,
        double initialBalance) {
}

