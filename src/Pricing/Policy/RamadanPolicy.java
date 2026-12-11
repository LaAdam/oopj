package Pricing.Policy;

import java.math.BigDecimal;

import DataTypes.DateRange;
import Guests.MembershipLevel;
import Pricing.Policy.PricingPolicy;

public class RamadanPolicy implements PricingPolicy {



@Override
public BigDecimal calculateFinalPrice(BigDecimal amount,DateRange DR,MembershipLevel tier){
  return amount.multiply(BigDecimal.valueOf(0.85));
}

@Override
public String getName() {return "RamdanPolicy";}
}