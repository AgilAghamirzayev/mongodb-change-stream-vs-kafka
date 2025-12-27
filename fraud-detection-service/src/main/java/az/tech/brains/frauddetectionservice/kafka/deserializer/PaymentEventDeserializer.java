package az.tech.brains.frauddetectionservice.kafka.deserializer;

import static java.nio.charset.StandardCharsets.UTF_8;

import az.tech.brains.frauddetectionservice.config.JsonMapperConfig;
import az.tech.brains.frauddetectionservice.kafka.event.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Deserializer;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEventDeserializer implements Deserializer<PaymentEvent> {

    @Override
    public PaymentEvent deserialize(String topic, byte[] data) {
        try {
            if (data == null) {
                log.warn("Null received while deserializing event");
                throw new SerializationException("Null received");
            }
            return JsonMapperConfig.jsonMapper().readValue(new String(data, UTF_8), PaymentEvent.class);
        } catch (Exception ex) {
            String payload = data == null ? null : new String(data, UTF_8);
            log.error("Failed to deserialize event {payload:{}, message:{}}", payload, ex.getMessage());
            throw new SerializationException("Failed to deserialize event");
        }
    }

}
