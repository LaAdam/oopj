package Pricing.Policy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class StandardPolicy implements PricingPolicy{
    

    @Override
   public BigDecimal calculateFinalPrice(BigDecimal amount,DateRange DR,MembershipLevel tier){
    LocalDate checkin =DR.getFirst();
    if(checkin.getMonth() == Month.JULY || checkin.getMonth() == Month.AUGUST )
       amount = amount.multiply(BigDecimal.valueOf(1.20));
    if(ChronoUnit.DAYS.between(DR.getFirst(),DR.getSecond()) >= 7 )
      amount =  amount.multiply(BigDecimal.valueOf(0.90));
    switch (tier) {
        case SILVER:
           amount= amount.multiply(BigDecimal.valueOf(0.95));
            break;
        case GOLD:
            amount= amount.multiply(BigDecimal.valueOf(0.90));
        default:
            break;
    }
    return amount.multiply(BigDecimal.valueOf(1.16));
}

    @Override
    public String getName() {return "StandardPolicy";}

}
