package com.banking.account.cmd;

import com.banking.account.cmd.api.command.*;
import com.banking.account.common.events.NotificationEvent;
import com.banking.cqrs.core.infrastructure.CommandDispatcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

import javax.annotation.PostConstruct;

@EnableEurekaClient
@SpringBootApplication
public class CommandApplication {

	@Autowired
	private CommandDispatcher commandDispatcher;

	@Autowired
	private CommandHandler commandHandler;

	public static void main(String[] args) {

		SpringApplication.run(CommandApplication.class, args);
	}

	@PostConstruct
	public void registerHandlers(){
		commandDispatcher.registerHandler(OpenAccountCommand.class, commandHandler::handle);
		commandDispatcher.registerHandler(DepositFundsCommand.class, commandHandler::handle);
		commandDispatcher.registerHandler(WithdrawFundsCommand.class, commandHandler::handle);
		commandDispatcher.registerHandler(CloseAccountCommand.class, commandHandler::handle);
		commandDispatcher.registerHandler(TransferFundsCommand.class,commandHandler::handle);
		commandDispatcher.registerHandler(NotificationCommand.class,commandHandler::handle);
		commandDispatcher.registerHandler(OpenIncidentCommand.class,commandHandler::handle);
		commandDispatcher.registerHandler(StatusIncidentCommand.class,commandHandler::handle);
		commandDispatcher.registerHandler(CloseIncidentCommand.class, commandHandler::handle);
	}
}
