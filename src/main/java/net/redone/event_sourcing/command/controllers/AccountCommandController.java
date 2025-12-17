package net.redone.event_sourcing.command.controllers;

import net.redone.event_sourcing.command.commands.AddAccountCommand;
import net.redone.event_sourcing.command.commands.CreditAccountCommand;
import net.redone.event_sourcing.command.commands.DebitAccountCommand;
import net.redone.event_sourcing.command.commands.UpdateAccountStatusCommand;
import net.redone.event_sourcing.command.dtos.AddNewAccountRequestDTO;
import net.redone.event_sourcing.command.dtos.CreditAccountRequestDTO;
import net.redone.event_sourcing.command.dtos.DebitAccountRequestDTO;
import net.redone.event_sourcing.command.dtos.UpdateAccountStatusDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    private CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO requestDTO) {
        return commandGateway.send(new AddAccountCommand(
            UUID.randomUUID().toString(),
            requestDTO.currency(),
            requestDTO.initialBalance()
        ));
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request){
        return commandGateway.send(new CreditAccountCommand(
            request.accountId(),
            request.amount(),
            request.currency()
        ));
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request){
        return commandGateway.send(new DebitAccountCommand(
            request.accountId(),
            request.amount(),
            request.currency()
        ));
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountStatusDTO request){
        return commandGateway.send(new UpdateAccountStatusCommand(
            request.accountId(),
            request.accountStatus()
        ));
    }
    @ExceptionHandler(Exception.class)
    public String exceptionHandler(Exception  exception){
        return exception.getMessage();
    }

    @GetMapping("/events/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream();
    }
}

