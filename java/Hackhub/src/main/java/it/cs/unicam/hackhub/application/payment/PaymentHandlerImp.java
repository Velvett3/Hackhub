package it.cs.unicam.hackhub.application.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class PaymentHandlerImp implements PaymentHandler {

    private static final Logger logger = LoggerFactory.getLogger(PaymentHandlerImp.class);

    @Override
    public void transferPrize(double amount, String teamName) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Prize amount must be greater than zero");
        }
        if (teamName == null || teamName.isBlank()) {
            throw new IllegalArgumentException("Team name cannot be null or empty");
        }

        // Mock transfer implementation (simulates external payment gateway)
        logger.info("Transferred prize of {} EUR to winning team '{}'", amount, teamName);
    }
}