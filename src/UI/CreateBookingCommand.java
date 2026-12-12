package UI;

import java.time.LocalDate;
import java.util.Scanner;

import Booking.Booking;
import Guests.Guest;
import Guests.MembershipLevel;
import Pricing.Policy.PoliciesManager;
import Services.DoubleRoom;
import Services.Room;
import Services.RoomStatus;


public class CreateBookingCommand extends  Command{
     BookingRepository repository;
     PoliciesManager PPM;
    CreateBookingCommand(BookingRepository repository,PoliciesManager PPM){
        this.PPM = PPM; this.repository = repository;
    }
    @Override
    public void execute() {
                Scanner scanner = new Scanner(System.in);
        this.repository = repository;
         

        System.out.print("Enter Booking ID: ");
        String bookingId = scanner.nextLine().trim();

        //for debugging purposes
        Guest guest = new Guest.GuestBuilder("Ahmed Mahmoud", "email@gmail.com", MembershipLevel.GOLD).build();
        Room room = new DoubleRoom("600",RoomStatus.AVAILABLE);

  
        System.out.print("Check-in Date (YYYY-MM-DD): ");
        LocalDate checkInDate = LocalDate.parse(scanner.nextLine().trim());

        System.out.print("Number of Nights: ");
        int nights = Integer.parseInt(scanner.nextLine().trim());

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
    }
}
