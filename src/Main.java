import java.math.BigDecimal;
import java.time.LocalDate;

import DataTypes.DateRange;
import Guests.MembershipLevel;
import Pricing.Policy.GoldRPolicy;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.RamadanPolicy;
import Pricing.Policy.RefundPolicy;
import Pricing.Policy.StandardPolicy;
import Pricing.Policy.StandardRPolicy;
import Pricing.PriceCalculation.BaseRoomPriceCalculator;
import Pricing.PriceCalculation.ExtraBedDeco;
import Pricing.PriceCalculation.LateCheckoutDeco;
import Pricing.PriceCalculation.PickupDeco;
import Pricing.PriceCalculation.PriceCalculator;
import Services.DoubleRoom;
import Services.Room;
import Services.RoomStatus;
import Services.SingleRoom;
import Services.SuiteRoom;

public class Main {

  //DEBUGGING!!!!
  public static void main(String[] args) {



    // 1. Setup sample rooms & manager
Room singleRoom = new SingleRoom("101", RoomStatus.AVAILABLE); // 50/night
Room doubleRoom = new DoubleRoom("201", RoomStatus.AVAILABLE); // 80 + 10 = 90/night
Room suiteRoom  = new SuiteRoom("301", RoomStatus.AVAILABLE);  // 150 + 30 = 180/night + 25 once

PoliciesManager manager = new PoliciesManager();
manager.setPricingPolicy(new StandardPolicy());

// P1: REGULAR, Single, 3 nights, check-in 10 March, no extras -> Expected: 174.00
PriceCalculator p1Calc = new BaseRoomPriceCalculator(singleRoom, 3);
BigDecimal p1 = manager.ApplyPolicy(
        p1Calc.calculatePrice(),
        new DateRange(LocalDate.of(2026, 3, 10), 3),
        MembershipLevel.REGULAR
);
System.out.println("P1: " + p1 + " | Expected: 174.00");

// P2: SILVER, Double, 2 nights, check-in 5 Nov, extra bed -> Expected: 231.42
PriceCalculator p2Calc = new ExtraBedDeco(new BaseRoomPriceCalculator(doubleRoom, 2), 2);
BigDecimal p2 = manager.ApplyPolicy(
        p2Calc.calculatePrice(),
        new DateRange(LocalDate.of(2026, 11, 5), 2),
        MembershipLevel.SILVER
);
System.out.println("P2: " + p2 + " | Expected: 231.42");

// P3: GOLD, Suite, 8 nights, check-in 1 July, pickup + late checkout -> Expected: 1702.56
PriceCalculator p3Calc = new LateCheckoutDeco(
        new PickupDeco(new BaseRoomPriceCalculator(suiteRoom, 8))
);
BigDecimal p3 = manager.ApplyPolicy(
        p3Calc.calculatePrice(),
        new DateRange(LocalDate.of(2026, 7, 1), 8),
        MembershipLevel.GOLD
);
System.out.println("P3: " + p3 + " | Expected: 1702.56");

// P4: RamadanPolicy, REGULAR, Double, 3 nights, check-in 15 Feb -> Expected: 266.22
manager.setPricingPolicy(new RamadanPolicy());
PriceCalculator p4Calc = new BaseRoomPriceCalculator(doubleRoom, 3);
BigDecimal p4 = manager.ApplyPolicy(
        p4Calc.calculatePrice(),
        new DateRange(LocalDate.of(2026, 2, 15), 3),
        MembershipLevel.REGULAR
);
System.out.println("P4: " + p4 + " | Expected: 266.22");

// P5 & Refund Tests (using P1's 174.00 total, check-in 10 March)
DateRange march10 = new DateRange(LocalDate.of(2026, 3, 10), 3);
RefundPolicy standardRefund = new StandardRPolicy();
RefundPolicy goldRefund = new GoldRPolicy();

System.out.println("Refund 9d (Standard): " +
        standardRefund.calculateFinalRefund(p1, march10, MembershipLevel.REGULAR, LocalDate.of(2026, 3, 1))
        + " | Expected: 174.00");

System.out.println("Refund 4d (Standard): " +
        standardRefund.calculateFinalRefund(p1, march10, MembershipLevel.REGULAR, LocalDate.of(2026, 3, 6))
        + " | Expected: 87.00");

System.out.println("Refund 1d (Standard): " +
        standardRefund.calculateFinalRefund(p1, march10, MembershipLevel.REGULAR, LocalDate.of(2026, 3, 9))
        + " | Expected: 0.00");

System.out.println("Refund 1d (Gold): " +
        goldRefund.calculateFinalRefund(p1, march10, MembershipLevel.GOLD, LocalDate.of(2026, 3, 9))
        + " | Expected: 174.00");

  }
}
