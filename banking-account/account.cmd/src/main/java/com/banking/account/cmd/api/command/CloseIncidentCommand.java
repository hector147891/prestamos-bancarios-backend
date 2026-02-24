package com.banking.account.cmd.api.command;

import com.banking.cqrs.core.commands.BaseCommand;

public class CloseIncidentCommand extends BaseCommand {
    public CloseIncidentCommand(String id) {super(id);}
}
