package Pricing.Policy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class StandardRPolicy implements RefundPolicy{

    @Override
    public BigDecimal calculateFinalRefund(BigDecimal amount, DateRange DR, MembershipLevel tier, LocalDate currDate) {
        int daysleft = ((int)ChronoUnit.DAYS.between(currDate,DR.getFirst()));
      if (daysleft < 2)
    return BigDecimal.valueOf(0);
      if(daysleft <=6)
        return amount.multiply(BigDecimal.valueOf(0.5));
    return amount;
}

}
