package Booking.states;

public class CHECKED_OUT extends BookingState{
private final String name = "CHECKED OUT";
protected CHECKED_OUT(String name) {
        super(name);
    }
@Override
public String getName() {
    return name;
}
}
