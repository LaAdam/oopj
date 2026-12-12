package Booking.states;

import java.math.BigDecimal;
import java.time.LocalDate;

import Booking.Booking;
import Guests.MembershipLevel;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.RefundPolicy;
import Services.RoomStatus;

public class CONFIRMED extends BookingState{
    protected CONFIRMED(String name) {
        super(name);
    }
@Override
public void checkIn(Booking booking, LocalDate currentDate) {
    if (currentDate.isBefore(booking.getDateRange().getFirst())) {
        throw new InvalidStateTransitionException("Too early");
    }else{
        booking.setState(new CHECKED_IN("CHECKED_IN"));
        booking.getRoom().setStatus(RoomStatus.OCCUPIED);
        System.out.println("Done.");
    }
}

@Override
public void markNoShow(Booking booking, LocalDate currentDate) {
    if (currentDate.isBefore(booking.getDateRange().getFirst())) {
        throw new InvalidStateTransitionException("Too early");
    }else{
        booking.setState(new NO_SHOW("NO_SHOW"));
        System.out.println("Done.");
    }
}

@Override
public void cancel(LocalDate currentDate, PoliciesManager policiesManager, RefundPolicy refundStrategy, PaymentProcessor processor, Booking booking) {
    BigDecimal refund = policiesManager.ApplyRefundPlicy(
        refundStrategy,
        booking.getTotalAmount(),
        booking.getDateRange(),
        booking.getGuest().getMembershipLevel(),
        currentDate
    );

    if (refund.compareTo(BigDecimal.ZERO) > 0) {
        boolean refunded = processor.Refund(refund, booking.getBookingId());
        if (!refunded) {
            throw new IllegalStateException("Refund failed at payment gateway.");
        }
    }

    booking.setRefundedAmount(refund);
    booking.setState(new CANCELLED("CANCELLED"));
    System.out.println("Done.");
}

}
