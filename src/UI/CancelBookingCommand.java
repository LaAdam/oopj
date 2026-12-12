package UI;

import java.time.LocalDate;

import Booking.Booking;
import Guests.MembershipLevel;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.GoldRPolicy;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.RefundPolicy;
import Pricing.Policy.StandardRPolicy;

public class CancelBookingCommand extends Command{
    private Booking booking;
    private LocalDate currenDate;
    private PoliciesManager policiesManager;
    private RefundPolicy refundStrategy;
    private PaymentProcessor processor;
    public CancelBookingCommand(Booking booking, LocalDate currDate,PoliciesManager policiesManager, PaymentProcessor paymentProcessor){
        if(booking.getGuest().getMembershipLevel() == MembershipLevel.GOLD)
            refundStrategy = new GoldRPolicy();
        else
            refundStrategy = new StandardRPolicy();

        this.booking = booking; this.currenDate = currDate; this.policiesManager = policiesManager; this.processor = paymentProcessor;
    }
    @Override
    public void execute() {
      booking.cancel(currenDate, policiesManager, refundStrategy, processor);
    }

    @Override
    public String getCommand() {
        return "CancelBooking";
    }

}
