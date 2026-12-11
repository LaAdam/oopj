package Pricing.Policy;

import java.math.BigDecimal;
import java.time.LocalDate;

import DataTypes.DateRange;
import Guests.MembershipLevel;

public class GoldRPolicy implements RefundPolicy{

    @Override
    public BigDecimal calculateFinalRefund(BigDecimal amount, DateRange DR, MembershipLevel tier, LocalDate currDate) {
      return amount;
    }

}
