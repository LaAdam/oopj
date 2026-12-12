package Pricing.Policy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class PoliciesManager {
private static PricingPolicy PPStrategy;

public BigDecimal ApplyPolicy(BigDecimal amount,DateRange DR, MembershipLevel tier){
    return PPStrategy.calculateFinalPrice(amount, DR, tier).setScale(2,RoundingMode.HALF_UP);
}

public BigDecimal ApplyRefundPlicy(RefundPolicy refundStrategy,BigDecimal amount,DateRange DR, MembershipLevel tier,LocalDate currentDate){
 return refundStrategy.calculateFinalRefund(amount, DR, tier, currentDate).setScale(2,RoundingMode.HALF_UP);
}

public static void setPricingPolicy(PricingPolicy strategy){
    PPStrategy = strategy;
}

public String getPricingPolicy(){return PPStrategy.getName();}
}
