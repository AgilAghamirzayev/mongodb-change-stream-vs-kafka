package az.tech.brains.frauddetectionservice.service;

import az.tech.brains.frauddetectionservice.kafka.event.PaymentEvent;
import java.math.BigDecimal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class FraudDetectionService {

    private static final BigDecimal FRAUD_THRESHOLD = new BigDecimal("10000");

    public void evaluate(PaymentEvent event) {
        if (event.getAmount().compareTo(FRAUD_THRESHOLD) > 0) {
            flagAsSuspicious(event);
        } else {
            log.info("Payment {} passed fraud checks", event.getPaymentId());
        }
    }

    private void flagAsSuspicious(PaymentEvent event) {
        log.warn("""
            🚨 FRAUD ALERT 🚨
            PaymentId: {}
            UserId: {}
            Amount: {} {}
            """,
            event.getPaymentId(),
            event.getUserId(),
            event.getAmount(),
            event.getCurrency()
        );

        // In real systems:
        // - send alert
        // - write to fraud DB
        // - trigger manual review
    }
}