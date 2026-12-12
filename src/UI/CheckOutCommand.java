package UI;

import Booking.Booking;

public class CheckOutCommand extends Command{
private Booking booking;

public CheckOutCommand(Booking booking){
    this.booking = booking;
}
public void execute(){
    booking.checkOut();
};
@Override
public String getCommand(){return "Checkout";}

}
