package net.redone.event_sourcing.command.dtos;

import net.redone.event_sourcing.enums.AccountStatus;

public record UpdateAccountStatusDTO(String accountId, AccountStatus accountStatus) {
}

