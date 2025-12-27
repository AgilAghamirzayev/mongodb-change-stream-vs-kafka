package az.tech.brain.paymentservice.model.request;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    private String userId;
    private BigDecimal amount;
    private String currency;

}