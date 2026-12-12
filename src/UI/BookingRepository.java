package UI;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

import Booking.Booking;

public class BookingRepository {
private Map<String,Booking> Bookings;

public void save(Booking booking){

}

public Collection<Booking> getAll(){

return Collections.unmodifiableCollection(Bookings.values());
}
}
