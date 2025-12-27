package az.tech.brain.paymentservice.service;

import az.tech.brain.paymentservice.document.OutboxPaymentEvent;
import az.tech.brain.paymentservice.document.Payment;
import az.tech.brain.paymentservice.model.enums.OutboxStatus;
import az.tech.brain.paymentservice.model.enums.PaymentStatus;
import az.tech.brain.paymentservice.model.request.PaymentRequest;
import az.tech.brain.paymentservice.model.response.PaymentResponse;
import az.tech.brain.paymentservice.repository.OutboxRepository;
import az.tech.brain.paymentservice.repository.PaymentRepository;
import java.time.Instant;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OutboxRepository outboxRepository;

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {

        Payment payment = Payment.builder()
                .userId(request.getUserId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status(PaymentStatus.COMPLETED)
                .createdAt(Instant.now())
                .build();

        paymentRepository.save(payment);

        OutboxPaymentEvent outboxEvent = OutboxPaymentEvent.builder()
                .aggregateType("PAYMENT")
                .aggregateId(payment.getId())
                .eventType("PAYMENT_COMPLETED")
                .payload(Map.of(
                        "paymentId", payment.getId(),
                        "userId", payment.getUserId(),
                        "amount", payment.getAmount(),
                        "currency", payment.getCurrency()
                ))
                .status(OutboxStatus.NEW)
                .createdAt(Instant.now())
                .build();

        outboxRepository.save(outboxEvent);

        return new PaymentResponse(payment.getId());
    }

}