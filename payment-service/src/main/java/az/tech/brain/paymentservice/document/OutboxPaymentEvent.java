package az.tech.brain.paymentservice.document;

import az.tech.brain.paymentservice.model.enums.OutboxStatus;
import java.time.Instant;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "outbox_paymemnt_events")
public class OutboxPaymentEvent {

    @Id
    private String id;
    private String aggregateType;   // PAYMENT
    private String aggregateId;     // paymentId
    private String eventType;       // PAYMENT_COMPLETED
    private Map<String, Object> payload;
    private OutboxStatus status;
    private Instant createdAt;
}