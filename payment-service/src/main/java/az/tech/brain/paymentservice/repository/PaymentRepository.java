package az.tech.brain.paymentservice.repository;

import az.tech.brain.paymentservice.document.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentRepository extends MongoRepository<Payment, String> {

}