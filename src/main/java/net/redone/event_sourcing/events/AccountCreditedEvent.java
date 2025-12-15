package net.redone.event_sourcing.events;

public record AccountCreditedEvent(String accountId, double amount,String currency) {
}

