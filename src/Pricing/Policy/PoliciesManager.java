package Pricing.Policy;

import java.math.BigDecimal;
import java.time.LocalDate;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class PoliciesManager {
private PricingPolicy PPStrategy;

public BigDecimal ApplyPolicy(BigDecimal amount,DateRange DR, MembershipLevel tier){
    return PPStrategy.calculateFinalPrice(amount, DR, tier);
}

public BigDecimal ApplyRefundPlicy(RefundPolicy refundStrategy,BigDecimal amount,DateRange DR, MembershipLevel tier,LocalDate currentDate){
 return refundStrategy.calculateFinalRefund(amount, DR, tier, currentDate);
}

public void setPricingPolicy(PricingPolicy strategy){
    PPStrategy = strategy;
}

public String getPricingPolicy(){return PPStrategy.getName();}
}
