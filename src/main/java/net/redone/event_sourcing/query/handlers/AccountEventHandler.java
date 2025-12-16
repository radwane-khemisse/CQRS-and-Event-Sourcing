package net.redone.event_sourcing.query.handlers;

import lombok.extern.slf4j.Slf4j;
import net.redone.event_sourcing.enums.OperationType;
import net.redone.event_sourcing.events.*;
import net.redone.event_sourcing.query.entities.Account;
import net.redone.event_sourcing.query.entities.AccountOperation;
import net.redone.event_sourcing.query.repository.AccountRepository;
import net.redone.event_sourcing.query.repository.OperationRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AccountEventHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;
    private QueryUpdateEmitter queryUpdateEmitter;
    public AccountEventHandler(AccountRepository accountRepository, OperationRepository operationRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    void on (AccountCreatedEvent event, EventMessage eventMessage){
        log.info("################# AccountCreatedEvent ################");
        Account account = Account.builder()
                .id(event.getAccountId())
                .balance(event.getInitialBalance())
                .currency(event.getCurrency())
                .status(event.getAccountStatus())
                .createdAt(eventMessage.getTimestamp())
                .build();
        accountRepository.save(account);
    }
    @EventHandler
    void on(AccountActivatedEvent event){
        log.info("################# AccountActivatedEvent ################");
        Account account = accountRepository.findById(event.accountId()).orElseThrow(()->new RuntimeException("Account not found"));
        account.setStatus(event.accountStatus());
        accountRepository.save(account);
    }
    @EventHandler
    public void on(AccountStatusUpdatedEvent event) {
        log.info("################# AccountStatusUpdatedEvent ################");
        Account account = accountRepository.findById(event.accountId()).get();
        account.setStatus(event.status());
        accountRepository.save(account);
    }
    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage) {
        log.info("################# AccountCreditedEvent ################");
        Account account = accountRepository.findById(event.accountId()).get();
        AccountOperation operation = AccountOperation.builder()
                .date(eventMessage.getTimestamp())
                .amount(event.amount())
                .type(OperationType.CREDIT)
                .account(account)
                .build();
        operationRepository.save(operation);
        account.setBalance(account.getBalance() + operation.getAmount());
        accountRepository.save(account);
        queryUpdateEmitter.emit(e->true, operation);
    }
    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage eventMessage) {
        log.info("################# AccountDebitedEvent ################");
        Account account = accountRepository.findById(event.accountId()).get();
        AccountOperation operation = AccountOperation.builder()
                .date(eventMessage.getTimestamp())
                .amount(event.amount())
                .type(OperationType.DEBIT)
                .account(account)
                .build();
        operationRepository.save(operation);
        account.setBalance(account.getBalance() - operation.getAmount());
        accountRepository.save(account);
        queryUpdateEmitter.emit(e->true, operation);
    }
}

