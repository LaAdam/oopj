package Pricing.Policy;

import java.math.BigDecimal;

import Pricing.Policy.PricingPolicy;

public class RamadanPolicy implements PricingPolicy {



@Override
public BigDecimal calculateFinalPrice(BigDecimal amount) {
  return BigDecimal.valueOf(100000000);
}
}