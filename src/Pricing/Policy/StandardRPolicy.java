package Pricing.Policy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class StandardRPolicy implements RefundPolicy{

    @Override
    public BigDecimal calculateFinalRefund(BigDecimal amount, DateRange DR, MembershipLevel tier, LocalDate currDate) {
        int daysleft = Period.between(currDate, DR.getFirst()).getDays();
      if (daysleft < 2)
    return BigDecimal.valueOf(0);
      if(daysleft <=6)
        return amount.multiply(BigDecimal.valueOf(0.5));
    return amount;
}

}
