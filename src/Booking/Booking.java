package Booking;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Booking.states.BookingState;
import Booking.states.PENDING;
import DataTypes.DateRange;
import Guests.Guest;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.RefundPolicy;
import Pricing.PriceCalculation.BaseRoomPriceCalculator;
import Pricing.PriceCalculation.ExtraBedDeco;
import Pricing.PriceCalculation.LateCheckoutDeco;
import Pricing.PriceCalculation.PickupDeco;
import Pricing.PriceCalculation.PriceCalculator;
import Services.Room;
public class Booking {
    private String bookingId;
    private Guest guest;
    private Room room;
    private List<String> extras;
    private String specialRequests;
    private BigDecimal totalAmount;
    private BigDecimal refundedAmount = BigDecimal.ZERO;
    private BookingState state;
    //observers
    private DateRange dateRange;


    private Booking(Builder builder){
    this.bookingId = builder.bookingId;
    this.guest = builder.guest;
    this.room = builder.room;
    this.extras = new ArrayList<>(builder.extras);
    this.specialRequests = builder.specialRequests;
    this.totalAmount = builder.totalAmount;
    this.dateRange = builder.dateRange;
    this.state = new PENDING("PENDING");
    }

    public void setTotalAmount(BigDecimal amount){this.totalAmount = amount;}
    public void setState(BookingState s){this.state = s;}
    public void setRefundedAmount(BigDecimal refund) {refundedAmount = refund;    }

    public void print(){System.out.print("\nBooking id:"+bookingId+" | Room type: "+ room.getClass().getSimpleName() +" | extras: ");
    for(String extra:extras){
    System.out.print(extra+ ",");
    }
    System.out.println(( specialRequests!=null ? (" | " + specialRequests):" | "   ) + "Total amount: "+totalAmount + (refundedAmount.equals(BigDecimal.ZERO) ? "":" | Refunded amount: "+refundedAmount+ " | Status: "+state.getName()));
    }
    public void checkIn(LocalDate currenDate){
                 state.checkIn(this, currenDate); 
    }
    public void checkOut(){
         state.checkOut(this);   
     }

    public void cancel(LocalDate currentDate, PoliciesManager policiesManager, RefundPolicy refundStrategy, PaymentProcessor processor) 
    {
          state.cancel(currentDate, policiesManager, refundStrategy, processor, this);             
    
    }
    public void markNoShow(LocalDate currDate){
        
         state.markNoShow(this, currDate);
    
    }
    public void pay(PaymentProcessor processor) {
    
        state.pay(processor, this);
}





    public BookingState getState(){return state;}
    public String getBookingId(){return bookingId;}
    public Guest getGuest(){return guest;}
    public Room getRoom(){return room;}
    public List<String> getExtras(){return Collections.unmodifiableList(extras);}
    public String getSpecialRequests(){return specialRequests;}
    public BigDecimal getTotalAmount(){return totalAmount;}
    public BigDecimal getRefundedAmount(){return refundedAmount;}

    
    public DateRange getDateRange() {return dateRange;}
    //  BUILDER

    public static class Builder{


    private String bookingId;
    private Guest guest;
    private Room room;


    private List<String> extras=new ArrayList<>();
    private String specialRequests;
    private BigDecimal totalAmount;
    PriceCalculator Calcu;


    //observers
    private DateRange dateRange;

    public Builder(String bookId,Guest guest,Room room,LocalDate checkin,int nights){
     this.bookingId = bookId;
     this.guest = guest;
     this.room = room;
     dateRange = new DateRange(checkin, nights);
     this.Calcu = new BaseRoomPriceCalculator(room, nights);
     

    }

    public Builder specialRequests(String req){
        this.specialRequests = req;
        return this;
    }
    public Builder addExtraBed(){
        int nights = (int) ChronoUnit.DAYS.between(dateRange.getFirst(), dateRange.getSecond());
        this.Calcu = new ExtraBedDeco(this.Calcu, nights);
        this.extras.add("Extra Bed");
        return this;
    }
    public Builder addAirportPickup(){
        this.Calcu = new PickupDeco(this.Calcu);
        this.extras.add("Airport Pickup");
        return this;
    }
    public Builder addLateCheckout(){
        this.Calcu = new LateCheckoutDeco(this.Calcu);
        this.extras.add("Late Checkout");
        return this;
    }

    public Booking build(){
        this.totalAmount = Calcu.calculatePrice();
        return new Booking(this);}
     
 
    }



}
