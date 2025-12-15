package net.redone.event_sourcing.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.redone.event_sourcing.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private String currency;
    private AccountStatus accountStatus;
}

