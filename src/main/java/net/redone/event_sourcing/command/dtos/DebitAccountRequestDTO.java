package net.redone.event_sourcing.command.dtos;

public record DebitAccountRequestDTO(String accountId, double amount,String currency) {
}

