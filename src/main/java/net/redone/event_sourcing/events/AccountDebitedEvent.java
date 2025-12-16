package net.redone.event_sourcing.events;

public record AccountDebitedEvent(String accountId, double amount,String currency) {
}

