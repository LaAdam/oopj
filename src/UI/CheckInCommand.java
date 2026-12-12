package UI;

import java.time.LocalDate;

import Booking.Booking;

public class CheckInCommand extends Command {

    private Booking booking;
    private LocalDate currenDate;

    public CheckInCommand(Booking booking, LocalDate cuDate){
        this.booking = booking;
        this.currenDate = cuDate;
    }

    public void execute(){
        booking.checkIn(currenDate);
    }
    @Override
    public String getCommand(){return "CheckIn";}

}
