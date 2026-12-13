
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.io.File; 
import java.io.FileNotFoundException;
import java.util.Scanner;

import Booking.Booking;
import PaymentProcess.FCAdapter;
import PaymentProcess.GPGAdapter;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.GoldRPolicy;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.PricingPolicy;
import Pricing.Policy.RamadanPolicy;
import Pricing.Policy.RefundPolicy;
import Pricing.Policy.StandardPolicy;
import Pricing.Policy.StandardRPolicy;
import Services.DoubleRoom;
import Services.Room;
import Services.RoomStatus;
import Services.SingleRoom;
import Services.SuiteRoom;
import UI.BookingRepository;
import UI.Command;
import UI.CreateBookingCommand;

public class Main {

    public static void main(String[] args) {
        Map<String,Room> Rooms = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        // Standard Rooms (Floor 1)
// Single Rooms (Floor 1)
Room r1 = new SingleRoom("101", RoomStatus.AVAILABLE);
Rooms.put("101", r1);

Room r2 = new SingleRoom("102", RoomStatus.AVAILABLE);
Rooms.put("102", r2);

Room r3 = new SingleRoom("103", RoomStatus.DIRTY);
Rooms.put("103", r3);

Room r4 = new SingleRoom("104", RoomStatus.AVAILABLE);
Rooms.put("104", r4);

// Double Rooms (Floor 2)
Room r5 = new DoubleRoom("201", RoomStatus.AVAILABLE);
Rooms.put("201", r5);

Room r6 = new DoubleRoom("202", RoomStatus.AVAILABLE);
Rooms.put("202", r6);

Room r7 = new DoubleRoom("203", RoomStatus.DIRTY);
Rooms.put("203", r7);

Room r8 = new DoubleRoom("204", RoomStatus.AVAILABLE);
Rooms.put("204", r8);

// Suite Rooms (Floor 5)
Room r9 = new SuiteRoom("501", RoomStatus.AVAILABLE);
Rooms.put("501", r9);

Room r10 = new SuiteRoom("502", RoomStatus.AVAILABLE);
Rooms.put("502", r10);

Room r11 = new SuiteRoom("503", RoomStatus.DIRTY);
Rooms.put("503", r11);

BookingRepository BR = new BookingRepository();
        PricingPolicy standard_policy = new StandardPolicy();
        PricingPolicy ramdan_policy = new RamadanPolicy();

        RefundPolicy Standard_RPolicy = new StandardRPolicy();
        RefundPolicy GoldMember = new GoldRPolicy();

        PoliciesManager policy = new PoliciesManager();
        PoliciesManager.setPricingPolicy(standard_policy);
        

        FCAdapter FC = new FCAdapter();
        GPGAdapter GPG = new GPGAdapter();

        PaymentProcessor PP = new PaymentProcessor(GPG);
        


Boolean quit = false;
int choice;
 Booking temp;
while(!quit){
    System.out.println("\nWhat would you like to do?");
    System.out.println("1)\tCreate booking\n"
                 + "2)\tPay a booking\n"
                 + "3)\tCancel booking\n"
                 + "4)\tCheckin a booking\n"
                 + "5)\tCheckout a booking\n"
                 + "6)\tMark a booking no show\n"
                 + "7)\tChange pricing policy (current Pricing policy: "+policy.getPricingPolicy()+")\n"
                 + "8)\tChange the payment provider (current payment provider: "+PP.getGateway()+")\n"
                 + "9)\tSee available rooms\n"
                 + "10)\tLoad rooms\n"
                 +"11)\tQuit");
     choice = scanner.nextInt();
    switch (choice) {
    case 1:
        try {
         Command CreateBooking = new CreateBookingCommand(BR, policy, Rooms);
         CreateBooking.execute();

        } catch (Exception e) {
            System.out.print("Booking failed due to: "+e.getLocalizedMessage());
        }
         
    break;
    case 2:
        System.out.print("Enter the booking's id:");
        for(Booking b:BR.getAll()){b.print();}

       temp = BR.getByID(scanner.next());
        if( temp != null)
            try {
              temp.pay(PP);
            } catch (Exception e) {
                System.out.println("Action failed due to: "+e.getLocalizedMessage());
            }
            
    break;
    case 3:
        System.out.print("Enter the booking's id:");
          for(Booking b:BR.getAll()){b.print();}
        temp = BR.getByID(scanner.next());
        if( temp != null)
            try{
           temp.cancel(LocalDate.now(), policy, GoldMember, PP);
             } catch (Exception e) {
                System.out.println("Action failed due to: "+e.getLocalizedMessage());
            }
    break;
    case 4:
        System.out.print("Enter the booking's id:");
          for(Booking b:BR.getAll()){b.print();}
         temp = BR.getByID(scanner.next());
        if( temp != null)
            try{
            temp.checkIn(LocalDate.now());
            } catch (Exception e) {
                System.out.println("Action failed due to: "+e.getLocalizedMessage());
            }
    break;
    case 5:
        System.out.print("Enter the booking's id:");
          for(Booking b:BR.getAll()){b.print();}
         temp = BR.getByID(scanner.next());
        if( temp != null)

            try{
            temp.checkOut();
             } catch (Exception e) {
                System.out.println("Action failed due to: "+e.getLocalizedMessage());
            }
    break;
    case 6:
        System.out.print("Enter the booking's id:");
          for(Booking b:BR.getAll()){b.print();}
        if(BR.getByID(scanner.next()) != null)
            try{
            BR.getByID(scanner.next()).markNoShow(LocalDate.now());
            } catch (Exception e) {
                System.out.println("Action failed due to: "+e.getLocalizedMessage());
            }
    break;
    case 7:
        if(policy.getPricingPolicy().equals("StandardPolicy"))
        policy.setPricingPolicy(ramdan_policy);
    else
        policy.setPricingPolicy(standard_policy);
    break;
    case 8:
        if(PP.getGateway().equals("GlobalPay"))
            PP.setGateway(FC);
        else
            PP.setGateway(GPG);
    break;
    case 9:
        for (Room room : Rooms.values()) {
    if (room.CanBeBooked()) 
        System.out.println(room.getRoomNumber()+"| Type:"+room.getClass());
    }
    break;
    case 10:
        //MOHAMMED IMPLMENT LOADING SYSTEM
        File file = new File("rooms.txt");
        try {
            Scanner fileScanner = new Scanner(file);
            // Implementation for loading room data
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    break;
    case 11:
        quit = true;
        break;
    default:
        System.out.println("Invalid choice. Please enter 1-11.");
}
            
}
        
    
    }


    }
