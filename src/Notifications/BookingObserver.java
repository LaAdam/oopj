package Notifications;

import Services.RoomStatus;

public interface BookingObserver {

    void updateStatus(RoomStatus status);
}