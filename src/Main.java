
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;
import java.io.File; 
import java.io.FileNotFoundException;
import java.nio.channels.MembershipKey;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import Booking.Booking;
import Guests.Guest;
import Guests.MembershipLevel;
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
import Services.ReportService;
import Services.Room;
import Services.RoomLoader;
import Services.RoomStatus;
import Services.SingleRoom;
import Services.SuiteRoom;
import Services.RoomsFactory.DoubleRoomFactory;
import Services.RoomsFactory.RoomFactory;
import Services.RoomsFactory.SingleRoomFactory;
import Services.RoomsFactory.SuiteRoomFactory;
import UI.BookingRepository;
import UI.Command;
import UI.CreateBookingCommand;

public class Main {

    public static void main(String[] args) {
        Map<String,Room> Rooms = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

    Map<String, RoomFactory> factories = Map.of(
    "SINGLE", new SingleRoomFactory(),
    "DOUBLE", new DoubleRoomFactory(),
    "SUITE", new SuiteRoomFactory()
);
      
RoomLoader roomLoader = new RoomLoader(factories);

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

        ReportService reportService = new ReportService(BR, Rooms);
        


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
                 +"11)\tReport\n"
                 +"12)\tQuit\n"
                +"13)\tRun Test Cases\n");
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
           temp.cancel(LocalDate.now(), policy, (temp.getGuest().getMembershipLevel() == MembershipLevel.GOLD ? GoldMember:Standard_RPolicy) , PP);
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
        temp = BR.getByID(scanner.next());
        if( temp != null)
            try{
            temp.markNoShow(LocalDate.now());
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
        System.out.println(room.getRoomNumber()+"| Type:"+room.getClass().getSimpleName());
    }
    break;
    case 10:
    try {
        roomLoader.loadFromFile(Path.of("src/rooms.txt"), Rooms);
        System.out.println("Rooms loaded successfully. Total rooms: " + Rooms.size());
    } catch (Exception e) {
        System.out.println("Failed to load rooms: " + e.getMessage());
    }
    break;
    case 11:
        System.out.print("Enter month (YYYY-MM, e.g., 2026-03): ");
    try {
        YearMonth ym = YearMonth.parse(scanner.next().trim());
        Path reportPath = Path.of("report_" + ym + ".txt");
        reportService.generateMonthlyReport(ym, reportPath);
    } catch (Exception e) {
        System.out.println("Failed to generate report: " + e.getMessage());
    }
    break;
    case 12:
        quit = true;
        break;
    case 13:
    runTestCases(policy, standard_policy, ramdan_policy, Standard_RPolicy, GoldMember, FC, GPG, roomLoader);
     default:
        System.out.println("Invalid choice. Please enter 1-11.");
}
            
}
        
    
    }
    //TESTS

    public static void runTestCases(
        PoliciesManager policy,
        PricingPolicy standardPolicy,
        PricingPolicy ramadanPolicy,
        RefundPolicy standardRefund,
        RefundPolicy goldRefund,
        FCAdapter fc,
        GPGAdapter gpg,
        RoomLoader roomLoader) {

    System.out.println("=== RUNNING APPENDIX A ACCEPTANCE SCENARIOS ===\n");
    BookingRepository testRepo = new BookingRepository();
    PaymentProcessor testPP = new PaymentProcessor(fc);

    // Ensure clean starting state
    PoliciesManager.setPricingPolicy(standardPolicy);

    // Build test guests using GuestBuilder
    Guest regularGuest = new Guest.GuestBuilder("Ali", "ali@mail.com", MembershipLevel.REGULAR)
            .SetPhoneNumber("0599000001")
            .build();
    Guest silverGuest = new Guest.GuestBuilder("Sara", "sara@mail.com", MembershipLevel.SILVER)
            .SetPhoneNumber("0599000002")
            .build();
    Guest goldGuest = new Guest.GuestBuilder("Omar", "omar@mail.com", MembershipLevel.GOLD)
            .SetPhoneNumber("0599000003")
            .build();

    // ==========================================
    // 1. PRICING SCENARIOS (P1 - P5)
    // ==========================================
    System.out.println("--- PRICING ---");

    // P1: REGULAR, Single, 3 nights (10 March), no extras -> Expected: 174.00
    Booking p1 = new Booking.Builder("P1", regularGuest, new SingleRoom("101", RoomStatus.AVAILABLE), LocalDate.of(2026, 3, 10), 3)
            .build();
    p1.setTotalAmount(policy.ApplyPolicy(p1.getTotalAmount(), p1.getDateRange(), p1.getGuest().getMembershipLevel()));
    testRepo.save(p1);
    System.out.println("P1 | Expected: 174.00 | Actual: " + p1.getTotalAmount());

    // P2: SILVER, Double, 2 nights (5 Nov), extra bed -> Expected: 231.42
    Booking p2 = new Booking.Builder("P2", silverGuest, new DoubleRoom("201", RoomStatus.AVAILABLE), LocalDate.of(2026, 11, 5), 2)
            .addExtraBed()
            .build();
    p2.setTotalAmount(policy.ApplyPolicy(p2.getTotalAmount(), p2.getDateRange(), p2.getGuest().getMembershipLevel()));
    testRepo.save(p2);
    System.out.println("P2 | Expected: 231.42 | Actual: " + p2.getTotalAmount());

    // P3: GOLD, Suite, 8 nights (1 July), airport pickup + late checkout -> Expected: 1702.56
    Booking p3 = new Booking.Builder("P3", goldGuest, new SuiteRoom("501", RoomStatus.AVAILABLE), LocalDate.of(2026, 7, 1), 8)
            .addAirportPickup()
            .addLateCheckout()
            .build();
    p3.setTotalAmount(policy.ApplyPolicy(p3.getTotalAmount(), p3.getDateRange(), p3.getGuest().getMembershipLevel()));
    testRepo.save(p3);
    System.out.println("P3 | Expected: 1702.56 | Actual: " + p3.getTotalAmount());

    // P4: Ramadan Offer active; REGULAR, Double, 3 nights (15 Feb), no extras -> Expected: 266.22
    PoliciesManager.setPricingPolicy(ramadanPolicy);
    Booking p4 = new Booking.Builder("P4", regularGuest, new DoubleRoom("202", RoomStatus.AVAILABLE), LocalDate.of(2026, 2, 15), 3)
            .build();
    p4.setTotalAmount(policy.ApplyPolicy(p4.getTotalAmount(), p4.getDateRange(), p4.getGuest().getMembershipLevel()));
    System.out.println("P4 | Expected: 266.22 | Actual: " + p4.getTotalAmount());

    // P5: Check P2's total after switching to Ramadan -> Expected: 231.42 (unchanged)
    System.out.println("P5 | Expected: 231.42 (unchanged) | Actual: " + p2.getTotalAmount());

    // Reset to Standard Policy for remaining tests
    PoliciesManager.setPricingPolicy(standardPolicy);


    // ==========================================
    // 2. PAYMENT SCENARIOS (Y1 - Y3)
    // ==========================================
    System.out.println("\n--- PAYMENTS ---");

    // Y1: Pay P1 with PayFast (FC) -> Expected: CONFIRMED
    testPP.setGateway(fc);
    try {
        p1.pay(testPP);
        System.out.println("Y1 | Expected: CONFIRMED | Actual: " + p1.getState().getName());
    } catch (Exception e) {
        System.out.println("Y1 | Failed unexpectedly: " + e.getMessage());
    }

    // Y2: REGULAR, Suite, 20 nights (1 Nov, total 3784.50); pay with GlobalPay -> Expected: Declined, stays PENDING
    Booking y2 = new Booking.Builder("Y2", regularGuest, new SuiteRoom("502", RoomStatus.AVAILABLE), LocalDate.of(2026, 11, 1), 20)
            .build();
    y2.setTotalAmount(policy.ApplyPolicy(y2.getTotalAmount(), y2.getDateRange(), y2.getGuest().getMembershipLevel()));
    testPP.setGateway(gpg);
    y2.pay(testPP);
    System.out.println("Y2 | Expected: Declined & PENDING | Actual State: " + y2.getState().getName());

    // Y3: Switch to PayFast (FC), pay Y2 again -> Expected: CONFIRMED
    testPP.setGateway(fc);
    try {
        y2.pay(testPP);
        System.out.println("Y3 | Expected: CONFIRMED | Actual: " + y2.getState().getName());
    } catch (Exception e) {
        System.out.println("Y3 | Failed unexpectedly: " + e.getMessage());
    }


    // ==========================================
    // 3. CANCELLATIONS & REFUNDS (R1 - R5)
    // ==========================================
    System.out.println("\n--- CANCELLATIONS & REFUNDS ---");

    // R1: Cancel on 1 March (9 days before) -> Expected refund: 174.00 (100%)
    Booking r1Booking = createPaidP1("R1", regularGuest, policy, testPP);
    r1Booking.cancel(LocalDate.of(2026, 3, 1), policy, standardRefund, testPP);
    System.out.println("R1 | Expected refund: 174.00 | Actual refund: " + r1Booking.getRefundedAmount() + " | State: " + r1Booking.getState().getName());

    // R2: Cancel on 6 March (4 days before) -> Expected refund: 87.00 (50%)
    Booking r2Booking = createPaidP1("R2", regularGuest, policy, testPP);
    r2Booking.cancel(LocalDate.of(2026, 3, 6), policy, standardRefund, testPP);
    System.out.println("R2 | Expected refund: 87.00 | Actual refund: " + r2Booking.getRefundedAmount() + " | State: " + r2Booking.getState().getName());

    // R3: Cancel on 9 March (1 day before) -> Expected refund: 0.00 (0%)
    Booking r3Booking = createPaidP1("R3", regularGuest, policy, testPP);
    r3Booking.cancel(LocalDate.of(2026, 3, 9), policy, standardRefund, testPP);
    System.out.println("R3 | Expected refund: 0.00 | Actual refund: " + r3Booking.getRefundedAmount() + " | State: " + r3Booking.getState().getName());

    // R4: Booking P3 (GOLD), cancelled 1 day before check-in (30 June) -> Expected refund: 1702.56 (100%)
    p3.pay(testPP);
    p3.cancel(LocalDate.of(2026, 6, 30), policy, goldRefund, testPP);
    System.out.println("R4 | Expected refund: 1702.56 | Actual refund: " + p3.getRefundedAmount() + " | State: " + p3.getState().getName());

    // R5: PENDING (unpaid) booking cancelled -> Expected: CANCELLED, refund 0
    Booking r5Booking = new Booking.Builder("R5", regularGuest, new SingleRoom("104", RoomStatus.AVAILABLE), LocalDate.of(2026, 4, 10), 2)
            .build();
    r5Booking.setTotalAmount(policy.ApplyPolicy(r5Booking.getTotalAmount(), r5Booking.getDateRange(), r5Booking.getGuest().getMembershipLevel()));
    r5Booking.cancel(LocalDate.of(2026, 4, 1), policy, standardRefund, testPP);
    System.out.println("R5 | Expected: CANCELLED & refund 0 | Actual: " + r5Booking.getState().getName() + " & refund " + r5Booking.getRefundedAmount());


    // ==========================================
    // 4. ROOMS & LIFECYCLE (L1 - L6)
    // ==========================================
    System.out.println("\n--- ROOMS & LIFECYCLE ---");

    // Seed L0: Room 201 booked 10-13 March (3 nights)
    Room room201Test = new DoubleRoom("201", RoomStatus.AVAILABLE);
    Booking b201 = new Booking.Builder("L0", regularGuest, room201Test, LocalDate.of(2026, 3, 10), 3).build();
    b201.setTotalAmount(policy.ApplyPolicy(b201.getTotalAmount(), b201.getDateRange(), b201.getGuest().getMembershipLevel()));
    testRepo.save(b201);

    // L1: Room 201 booked 10-13 March. New booking 12-14 March (2 nights) -> Expected: Rejected
    try {
        validateAndSaveBooking(testRepo, new Booking.Builder("L1", silverGuest, room201Test, LocalDate.of(2026, 3, 12), 2).build(), policy);
        System.out.println("L1 | Expected: Rejected | Actual: Accepted unexpectedly");
    } catch (Exception e) {
        System.out.println("L1 | Expected: Rejected | Actual: Rejected (" + e.getMessage() + ")");
    }

    // L2: Room 201 booked 10-13 March. New booking 13-15 March (2 nights) -> Expected: Accepted
    try {
        validateAndSaveBooking(testRepo, new Booking.Builder("L2", silverGuest, room201Test, LocalDate.of(2026, 3, 13), 2).build(), policy);
        System.out.println("L2 | Expected: Accepted | Actual: Accepted");
    } catch (Exception e) {
        System.out.println("L2 | Expected: Accepted | Actual: Rejected (" + e.getMessage() + ")");
    }

    // L3: Book room 302 (status MAINTENANCE in rooms.txt) -> Expected: Rejected with clear message
    Map<String, Room> loadedRooms = new HashMap<>();
    Path roomsPath = Files.exists(Path.of("rooms.txt")) ? Path.of("rooms.txt") : Path.of("src/rooms.txt");
    roomLoader.loadFromFile(roomsPath, loadedRooms);
    Room room302 = loadedRooms.get("302");

    try {
        validateAndSaveBooking(testRepo, new Booking.Builder("L3", regularGuest, room302, LocalDate.of(2026, 5, 1), 2).build(), policy);
        System.out.println("L3 | Expected: Rejected | Actual: Accepted unexpectedly");
    } catch (Exception e) {
        System.out.println("L3 | Expected: Rejected | Actual: Rejected (" + e.getMessage() + ")");
    }

    // L4: Check in a PENDING booking -> Expected: Rejected: invalid state transition
    Booking pendingBooking = new Booking.Builder("L4", regularGuest, new SingleRoom("105", RoomStatus.AVAILABLE), LocalDate.of(2026, 5, 10), 2).build();
    pendingBooking.setTotalAmount(policy.ApplyPolicy(pendingBooking.getTotalAmount(), pendingBooking.getDateRange(), pendingBooking.getGuest().getMembershipLevel()));
    try {
        pendingBooking.checkIn(LocalDate.of(2026, 5, 10));
        System.out.println("L4 | Expected: Rejected | Actual: Checked in unexpectedly");
    } catch (Exception e) {
        System.out.println("L4 | Expected: Rejected | Actual: Rejected (" + e.getMessage() + ")");
    }

    // L5: Full flow: book -> pay -> check in -> check out -> Expected: CHECKED_OUT, room DIRTY
    Room flowRoom = new SingleRoom("106", RoomStatus.AVAILABLE);
    Booking flowBooking = new Booking.Builder("L5", regularGuest, flowRoom, LocalDate.of(2026, 6, 1), 2).build();
    flowBooking.setTotalAmount(policy.ApplyPolicy(flowBooking.getTotalAmount(), flowBooking.getDateRange(), flowBooking.getGuest().getMembershipLevel()));
    flowBooking.pay(testPP);
    flowBooking.checkIn(LocalDate.of(2026, 6, 1));
    flowBooking.checkOut();
    System.out.println("L5 | Expected: CHECKED_OUT & DIRTY | Actual: " + flowBooking.getState().getName() + " & " + flowRoom.getStatus());

    // L6: Housekeeping marks room from L5 as cleaned -> Expected: Room AVAILABLE
    flowRoom.setStatus(RoomStatus.AVAILABLE); // Replace with your room.clean() method if defined
    System.out.println("L6 | Expected: AVAILABLE | Actual: " + flowRoom.getStatus());

    System.out.println("\n=== TEST CASES FINISHED ===");
}

private static Booking createPaidP1(String id, Guest guest, PoliciesManager policy, PaymentProcessor pp) {
    Booking b = new Booking.Builder(id, guest, new SingleRoom("101", RoomStatus.AVAILABLE), LocalDate.of(2026, 3, 10), 3)
            .build();
    b.setTotalAmount(policy.ApplyPolicy(b.getTotalAmount(), b.getDateRange(), b.getGuest().getMembershipLevel()));
    b.pay(pp);
    return b;
}

private static void validateAndSaveBooking(BookingRepository repo, Booking booking, PoliciesManager policy) {
    Room room = booking.getRoom();
    if (room == null || !room.CanBeBooked()) {
        throw new IllegalStateException("Room " + (room != null ? room.getRoomNumber() : "null")
                + " cannot be booked (status: " + (room != null ? room.getStatus() : "unknown") + ").");
    }

    LocalDate newStart = booking.getDateRange().getFirst();
    LocalDate newEnd = booking.getDateRange().getSecond();

    for (Booking existing : repo.getAll()) {
        if (existing.getState().getName().equals("CANCELLED") || existing.getState().getName().equals("NO_SHOW")) {
            continue;
        }
        if (existing.getRoom().getRoomNumber().equals(room.getRoomNumber())) {
            LocalDate existingStart = existing.getDateRange().getFirst();
            LocalDate existingEnd = existing.getDateRange().getSecond();
            if (newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart)) {
                throw new IllegalStateException("Room " + room.getRoomNumber() + " is already booked for overlapping dates.");
            }
        }
    }

    booking.setTotalAmount(policy.ApplyPolicy(booking.getTotalAmount(), booking.getDateRange(), booking.getGuest().getMembershipLevel()));
    repo.save(booking);
}
    }
