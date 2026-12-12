package oopj.src.Notifications;

import oopj.src.Services.RoomStatus;

public interface BookingObserver {

    void updateStatus(RoomStatus status);
}