package Pricing.Policy;

import java.math.BigDecimal;

import DataTypes.DateRange;


public interface PricingPolicy {
public BigDecimal calculateFinalPrice(BigDecimal amount,DateRange DR,MembershipLevel tier);
}
