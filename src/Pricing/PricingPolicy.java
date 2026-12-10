package PaymentProcess;

import java.math.BigDecimal;

public interface PricingPolicy {
public BigDecimal calculateFinalPrice(BigDecimal amount);
}
