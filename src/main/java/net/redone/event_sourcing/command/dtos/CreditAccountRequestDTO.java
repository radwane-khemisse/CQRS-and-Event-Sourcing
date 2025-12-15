package net.redone.event_sourcing.command.dtos;

public record CreditAccountRequestDTO(String accountId, double amount,String currency) {
}

