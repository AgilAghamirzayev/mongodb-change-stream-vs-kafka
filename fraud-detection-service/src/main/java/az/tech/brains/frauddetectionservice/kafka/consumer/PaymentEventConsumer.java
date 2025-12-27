package az.tech.brains.frauddetectionservice.kafka.consumer;

import az.tech.brains.frauddetectionservice.kafka.event.PaymentEvent;
import az.tech.brains.frauddetectionservice.service.FraudDetectionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.ConversionException;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.serializer.DeserializationException;
import org.springframework.messaging.converter.MessageConversionException;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.invocation.MethodArgumentResolutionException;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEventConsumer {

    private final FraudDetectionService fraudDetectionService;

    @KafkaListener(
            topics = "${spring.kafka.fraud-detection-events.topic.name}",
            groupId = "${spring.kafka.fraud-detection-events.consumer.group-id}"
    )
    @RetryableTopic(
            retryTopicSuffix = "${spring.kafka.fraud-detection-events.topic.suffix.retry}",
            dltTopicSuffix = "${spring.kafka.fraud-detection-events.topic.suffix.dlt}",
            topicSuffixingStrategy = TopicSuffixingStrategy.SUFFIX_WITH_INDEX_VALUE,
            exclude = {
                    DeserializationException.class,
                    MessageConversionException.class,
                    ConversionException.class,
                    MethodArgumentResolutionException.class,
                    NoSuchMethodException.class,
                    ClassCastException.class,
                    IllegalArgumentException.class
            }
    )
    public void consume(@Payload PaymentEvent event, Acknowledgment ack) {
        log.info("Received payment event: {}", event);

        fraudDetectionService.evaluate(event);
        ack.acknowledge();
    }

    @DltHandler
    public void handleDlt(PaymentEvent event) {
        log.error("Message sent to DLT! payment-id={}", event.getPaymentId());
    }


}
