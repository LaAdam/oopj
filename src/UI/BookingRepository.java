package UI;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import Booking.Booking;

public class BookingRepository {
private Map<String,Booking> Bookings = new HashMap<>();

public void save(Booking booking){
    Bookings.put(booking.getBookingId(),booking);

}

public Collection<Booking> getAll(){

return Collections.unmodifiableCollection(Bookings.values());
}

public Booking getByID(String bookingId){
    if(Bookings.containsKey(bookingId))
     return Bookings.get(bookingId);
    System.out.println("Booking doesn\'t exist");
    return null;
}
public String generateID(){
   return  Integer.toString(Bookings.size());
}
}
