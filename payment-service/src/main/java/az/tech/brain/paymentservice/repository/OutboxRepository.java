package az.tech.brain.paymentservice.repository;

import az.tech.brain.paymentservice.document.OutboxPaymentEvent;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OutboxRepository extends MongoRepository<OutboxPaymentEvent, String> {

}