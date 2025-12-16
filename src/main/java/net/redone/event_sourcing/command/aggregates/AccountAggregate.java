package net.redone.event_sourcing.command.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.redone.event_sourcing.command.commands.AddAccountCommand;
import net.redone.event_sourcing.command.commands.CreditAccountCommand;
import net.redone.event_sourcing.command.commands.DebitAccountCommand;
import net.redone.event_sourcing.command.commands.UpdateAccountStatusCommand;
import net.redone.event_sourcing.enums.AccountStatus;
import net.redone.event_sourcing.events.AccountActivatedEvent;
import net.redone.event_sourcing.events.AccountCreatedEvent;
import net.redone.event_sourcing.events.AccountCreditedEvent;
import net.redone.event_sourcing.events.AccountDebitedEvent;
import net.redone.event_sourcing.events.AccountStatusUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Slf4j
@Aggregate
public class AccountAggregate {
    @AggregateIdentifier
    //@Id
    private String accountId ;
    private double currentBalance;
    private String currency;
    private AccountStatus status;

    public AccountAggregate() {
    }
    @CommandHandler
    public AccountAggregate(AddAccountCommand command) {
        log.info("CreateAccount Command Received");
        if (command.getInitialBalance()<0) throw  new IllegalArgumentException("Balance negative exception");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.CREATED
        ));
        AggregateLifecycle.apply(new AccountActivatedEvent(
                command.getId(),
                AccountStatus.ACTIVATED
        ));


    }
    @CommandHandler
    public void handleCommand(CreditAccountCommand command){
        log.info("CreditAccountCommand Command Received");
        if (!status.equals(AccountStatus.ACTIVATED)) throw  new RuntimeException("This account can not be debited because of the account is not activated. The current status is "+status);
        if(command.getAmount()<0) throw  new IllegalArgumentException("Amount negative exception");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler
    public void handleCommand(DebitAccountCommand command){
        log.info("DebitAccountCommand Command Received");
        if (!status.equals(AccountStatus.ACTIVATED)) throw  new RuntimeException("This account can not be debited because of the account is not activated. The current status is "+status);
        if (command.getAmount()>currentBalance) throw  new RuntimeException("Balance not sufficient exception");
        AggregateLifecycle.apply(new AccountDebitedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler
    public void handleCommand(UpdateAccountStatusCommand command){
        log.info("UpdateAccountStatusCommand Command Received");
        if (status.equals(command.getAccountStatus())) throw  new RuntimeException("This account is already the "+status+ " state");
        AggregateLifecycle.apply(new AccountStatusUpdatedEvent(
                command.getId(),
                command.getAccountStatus()
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("AccountCreatedEvent occurred");
        this.accountId =event.getAccountId();
        this.currentBalance = event.getInitialBalance();
        this.currency = event.getCurrency();
        this.status = event.getAccountStatus();
    }
    @EventSourcingHandler
    public void on(AccountActivatedEvent event){
        log.info("AccountActivatedEvent occurred");
        this.accountId =event.accountId();
        this.status = event.accountStatus();
    }
    @EventSourcingHandler
    //@EventHandler
    public void on(AccountCreditedEvent event){
        log.info("AccountCreditedEvent occurred");
        this.accountId =event.accountId();
        this.currentBalance = this.currentBalance + event.amount();
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("AccountDebitedEvent occurred");
        this.accountId =event.accountId();
        this.currentBalance = this.currentBalance - event.amount();
    }

    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("AccountStatusUpdatedEvent occured");
        this.accountId =event.accountId();
        this.status = event.status();
    }
}

