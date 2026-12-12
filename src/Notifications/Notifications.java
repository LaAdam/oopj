package oopj.src.Notifications;

import oopj.src.Services.RoomStatus;

import java.util.List;
import java.util.ArrayList;

public class Notifications implements BookingSubject {
private List<BookingObserver> observers;
public Notifications()
{
    observers=new ArrayList<>();
}    

@Override
   public void registerObserver(BookingObserver observer)
   {
observers.add(observer);
   }

@Override
public void removeObserver(BookingObserver observer){
observers.remove(observer);
}



  @Override
    public void notifyObservers(RoomStatus status) {
        for (BookingObserver observer : observers) {
            observer.updateStatus(status);
        }
    }


public void sendNotification(RoomStatus status)
{
notifyObservers(status);
}



}