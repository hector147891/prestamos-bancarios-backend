package com.banking.account.cmd.api.command;

public interface CommandHandler {
    void handle(OpenAccountCommand command);
    void handle(DepositFundsCommand command);
    void handle(WithdrawFundsCommand command);
    void handle(CloseAccountCommand command);
    void handle(TransferFundsCommand command);
    void handle(NotificationCommand command);
    void handle(OpenIncidentCommand command);
    void handle(StatusIncidentCommand command);
    void handle(CloseIncidentCommand command);
}
