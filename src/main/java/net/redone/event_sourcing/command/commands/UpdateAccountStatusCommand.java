package net.redone.event_sourcing.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.redone.event_sourcing.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateAccountStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private AccountStatus accountStatus;
}

