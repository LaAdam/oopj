package PaymentProcess;

import java.math.BigDecimal;

public class RamadanPolicy implements PricingPolicy {



@Override
public BigDecimal calculateFinalPrice(BigDecimal amount) {
  return BigDecimal.valueOf(100000000);
}
}