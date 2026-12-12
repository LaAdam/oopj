package Booking.states;

import java.time.LocalDate;

import Booking.Booking;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.RefundPolicy;


public abstract class BookingState {
 private String name = "state";
 public String getName(){
    return name;
 }

 protected BookingState(String name) {
        this.name = name;
    }

 public void pay(PaymentProcessor processor, Booking booking) {
        throw new InvalidStateTransitionException(
            "Cannot pay for a booking in " + name + " state."
        );
    }

    public void checkIn(Booking booking, LocalDate currentDate) {
        throw new InvalidStateTransitionException(
            "Cannot check in a booking in " + name + " state."
        );
    }

    public void undoCheckIn(Booking booking) {
        throw new InvalidStateTransitionException(
            "Cannot undo check-in for a booking in " + name + " state."
        );
    }

    public void checkOut(Booking booking) {
        throw new InvalidStateTransitionException(
            "Cannot check out a booking in " + name + " state."
        );
    }

    public void undoCheckOut(Booking booking) {
        throw new InvalidStateTransitionException(
            "Cannot undo check-out for a booking in " + name + " state."
        );
    }

public void cancel(LocalDate currentDate, PoliciesManager policiesManager, RefundPolicy refundStrategy, PaymentProcessor processor, Booking booking) {
        throw new InvalidStateTransitionException(
            "Cannot cancel a booking in " + name + " state."
        );
    }

    public void markNoShow(Booking booking, LocalDate currentDate) {
        throw new InvalidStateTransitionException(
            "Cannot mark no-show for a booking in " + name + " state."
        );
    }
}
