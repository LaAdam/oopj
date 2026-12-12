package Booking.states;

import java.time.LocalDate;

import Booking.Booking;

public class CHECKED_IN extends BookingState {

private final String name = "CHECKED IN";
protected CHECKED_IN(String name) {
        super(name);
    }
@Override
public void checkOut(Booking booking) {
    booking.setState(new CHECKED_OUT("CHECKED_OUT"));
    booking.getRoom().MarkDirty();
     System.out.println("Done.");

}


}
