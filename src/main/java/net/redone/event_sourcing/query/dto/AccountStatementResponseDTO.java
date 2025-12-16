package net.redone.event_sourcing.query.dto;

import net.redone.event_sourcing.query.entities.Account;
import net.redone.event_sourcing.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(
        Account account,
        List<AccountOperation> accountOperations
) {
}

