package Booking.states;

public class CANCELLED extends BookingState{

private final String name = "CANCELLED";

protected CANCELLED(String name) {
        super(name);
    }
    
@Override
public String getName() {
    return name;
}
}
