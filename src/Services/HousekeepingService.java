package oopj.src.Services;
import oopj.src.Notifications.BookingObserver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HousekeepingService implements BookingObserver  {
    private final List<Room> rooms;

    public HousekeepingService(List<Room> rooms) {
        this.rooms = new ArrayList<>(rooms);
    }

    public List<Room> listCleaningTasks() {
        List<Room> dirtyRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getStatus() == RoomStatus.DIRTY) {
                dirtyRooms.add(room);
            }
        }
        return Collections.unmodifiableList(dirtyRooms);
    }

    public void markRoomAsCleaned(Room room) {
        room.MarkCleaned();
    }
@Override
    public void updateStatus(RoomStatus status) {
        System.out.println(
            "HouseKeeping notified: Room status changed to " + status
        );
    }
}