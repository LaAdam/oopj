package Booking.states;

import java.time.LocalDate;

import Booking.Booking;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.RefundPolicy;

public class PENDING extends BookingState {

private final String name = "Pending";
public PENDING(String name) {
        super(name);
    }
@Override
public void pay(PaymentProcessor processor, Booking booking) {
   if(processor.Pay(booking.getTotalAmount(),booking.getBookingId())){
    booking.setState(new CONFIRMED("CONFIRMED"));
    System.out.println("Done.");
   }else{
    System.out.println("Due to an error during the payment booking isn't confirmed.");
   }

}
@Override
public void cancel(LocalDate currentDate, PoliciesManager policiesManager, RefundPolicy refundStrategy, PaymentProcessor processor, Booking booking) {
booking.setState(new CANCELLED("CANCELLED"));
System.out.println("Done.");

}
}
