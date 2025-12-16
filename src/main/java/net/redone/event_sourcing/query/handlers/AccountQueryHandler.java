package net.redone.event_sourcing.query.handlers;

import lombok.extern.slf4j.Slf4j;
import net.redone.event_sourcing.query.dto.AccountStatementResponseDTO;
import net.redone.event_sourcing.query.entities.Account;
import net.redone.event_sourcing.query.entities.AccountOperation;
import net.redone.event_sourcing.query.queries.GetAccountStatement;
import net.redone.event_sourcing.query.queries.GetAllAccounts;
import net.redone.event_sourcing.query.queries.WatchEventQuery;
import net.redone.event_sourcing.query.repository.AccountRepository;
import net.redone.event_sourcing.query.repository.OperationRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;


    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.accountRepository = accountRepository;
        this.operationRepository = operationRepository;
    }
    @QueryHandler
    public List<Account> on(GetAllAccounts query){
        return accountRepository.findAll();
    }
    @QueryHandler
    public AccountStatementResponseDTO on(GetAccountStatement query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatementResponseDTO(account, operations);
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query){
        return AccountOperation.builder().build();
    }
}

