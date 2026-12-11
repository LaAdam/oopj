package Pricing.Policy;

import java.math.BigDecimal;
import java.math.RoundingMode;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class RamadanPolicy implements PricingPolicy {



@Override
public BigDecimal calculateFinalPrice(BigDecimal amount,DateRange DR,MembershipLevel tier){
  return amount.multiply(BigDecimal.valueOf(0.85)).multiply(BigDecimal.valueOf(1.16).setScale(2,RoundingMode.HALF_UP));
}

@Override
public String getName() {return "RamdanPolicy";}
}