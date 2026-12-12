package Booking.states;

public class NO_SHOW extends BookingState{
protected NO_SHOW(String name) {
        super(name);
    }
private final String name = "NO SHOW";
@Override
public String getName() {
    return name;
}
}
