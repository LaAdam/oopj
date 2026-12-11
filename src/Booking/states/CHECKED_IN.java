package Booking.states;

import java.time.LocalDate;

import Booking.Booking;

public class CHECKED_IN extends BookingState {
private final String name = "CHECKED IN";
@Override
public void checkOut(Booking booking) {
    booking.setState(new CHECKED_OUT());
     System.out.println("Done.");

}


}
