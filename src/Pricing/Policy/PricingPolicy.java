package Pricing.Policy;

import java.math.BigDecimal;

import DataTypes.DateRange;
import Guests.MembershipLevel;


public interface PricingPolicy {
public BigDecimal calculateFinalPrice(BigDecimal amount,DateRange DR,MembershipLevel tier);
public String getName();

}
