package Pricing.Policy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class StandardPolicy implements PricingPolicy{
    

    @Override
   public BigDecimal calculateFinalPrice(BigDecimal amount,DateRange DR,MembershipLevel tier){
 
    LocalDate checkin =DR.getFirst();
    if(checkin.getMonth() == Month.JULY || checkin.getMonth() == Month.AUGUST )
        amount.multiply(BigDecimal.valueOf(1.20));
    if(Period.between(DR.getFirst(),DR.getSecond()).getDays() <= 7 )
        amount.multiply(BigDecimal.valueOf(0.90));
    switch (tier) {
        case SILVER:
            amount.multiply(BigDecimal.valueOf(0.95));
            break;
        case GOLD:
            amount.multiply(BigDecimal.valueOf(0.90));
        default:
            break;
    }
    return amount.multiply(BigDecimal.valueOf(1.16).setScale(2,RoundingMode.HALF_UP));
}

    @Override
    public String getName() {return "StandardPolicy";}

}
