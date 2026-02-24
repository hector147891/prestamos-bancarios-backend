package com.banking.account.query.infrastructure.consumers;

import com.banking.account.common.events.*;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;

public interface EventConsumer {
    void consume(@Payload AccountOpenedEvent event, Acknowledgment ack);
    void consume(@Payload FundsDepositedEvent event, Acknowledgment ack);
    void consume(@Payload FundsWithdrawnEvent event, Acknowledgment ack);
    void consume(@Payload AccountClosedEvent event, Acknowledgment ack);
    void consume(@Payload TransferFundsEvent event, Acknowledgment ack);
    void consume(@Payload IncidentOpenedEvent event, Acknowledgment ack);
}
