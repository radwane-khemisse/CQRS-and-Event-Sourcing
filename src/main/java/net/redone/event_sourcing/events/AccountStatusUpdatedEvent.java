package net.redone.event_sourcing.events;

import net.redone.event_sourcing.enums.AccountStatus;

public record AccountStatusUpdatedEvent(String accountId, AccountStatus status) {
}

