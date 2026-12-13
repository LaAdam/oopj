package UI;

import java.time.LocalDate;
import java.util.Map;
import java.util.Scanner;

import Booking.Booking;
import Guests.Guest;
import Guests.MembershipLevel;
import Pricing.Policy.PoliciesManager;
import Services.Room;



public class CreateBookingCommand extends  Command{
     private BookingRepository repository;
     private PoliciesManager PPM;
     private Map<String,Room> Rooms;
    public CreateBookingCommand(BookingRepository repository,PoliciesManager PPM,Map<String,Room> Rooms){
        this.PPM = PPM; this.repository = repository; this.Rooms = Rooms;

    }
    @Override
    public void execute() {
        
        Scanner scanner = new Scanner(System.in);
        this.repository = repository;
         

    
        String bookingId = repository.generateID();

System.out.print("Enter Guest Name: ");
        String guestName = scanner.nextLine().trim();

        System.out.print("Enter Guest Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter Guest Phone Number (press Enter to skip): ");
        String phone = scanner.nextLine().trim();

        System.out.print("Membership Level (REGULAR / SILVER / GOLD): ");
        MembershipLevel level = MembershipLevel.valueOf(scanner.nextLine().trim().toUpperCase());

        Guest.GuestBuilder guestBuilder = new Guest.GuestBuilder(guestName, email, level);
        if (!phone.isEmpty()) {
            guestBuilder.SetPhoneNumber(phone);
        }
        Guest guest = guestBuilder.build();


        System.out.print("Enter Room Number: ");
        String roomNumber = scanner.nextLine().trim();
        Room room = Rooms.get(roomNumber);


        if (!room.CanBeBooked()) {
            throw new IllegalStateException("Room " + roomNumber + " cannot be booked (status: " + room.getStatus() + ").");
        }
  
        System.out.print("Check-in Date (YYYY-MM-DD): ");
        LocalDate checkInDate = LocalDate.parse(scanner.nextLine().trim());

        


        System.out.print("Number of Nights: ");
        int nights = Integer.parseInt(scanner.nextLine().trim());


        LocalDate newStart = checkInDate;
LocalDate newEnd = checkInDate.plusDays(nights);

for (Booking existing : repository.getAll()) {
    
    if (existing.getState().getName().equals("CANCELLED") || existing.getState().getName().equals("NO_SHOW")) {
        continue;
    }

    if (existing.getRoom().getRoomNumber().equals(roomNumber)) {
        LocalDate existingStart = existing.getDateRange().getFirst();
        LocalDate existingEnd = existing.getDateRange().getSecond();
        if (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart)) {
            throw new IllegalStateException("Room " + roomNumber + " is already booked for overlapping dates.");
        }
    }
}
        Booking.Builder builder = new Booking.Builder(bookingId, guest, room, checkInDate, nights);

        System.out.print("Add Extra Bed? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            builder.addExtraBed();
        }

        System.out.print("Add Airport Pickup? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            builder.addAirportPickup();
        }

        System.out.print("Add Late Checkout? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            builder.addLateCheckout();
        }

        System.out.print("Special Requests (press Enter to skip): ");
        String requests = scanner.nextLine().trim();
        if (!requests.isEmpty()) {
            builder.specialRequests(requests);
        }

         Booking booking = builder.build();
         booking.setTotalAmount(PPM.ApplyPolicy(booking.getTotalAmount(), booking.getDateRange(), guest.getMembershipLevel()));
         repository.save(booking);
         System.out.println("Booking [" + booking.getBookingId() + "] created. Total: " + booking.getTotalAmount());
    }
     @Override
    public String getCommand(){return "CreateBooking";}
}
