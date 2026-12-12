package oopj.src.Notifications;

import oopj.src.Services.RoomStatus;

public interface BookingSubject {

    void registerObserver(BookingObserver observer);
    void removeObserver(BookingObserver observer);
      void notifyObservers(RoomStatus status);
}