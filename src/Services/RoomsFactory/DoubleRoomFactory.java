package Services.RoomsFactory;
import Services.Room;
import Services.RoomStatus;
import Services.DoubleRoom;
public class DoubleRoomFactory implements RoomFactory {
    @Override
    public Room createRoom(String roomNumber, RoomStatus status) {
        return new DoubleRoom(roomNumber, status);
    }

}
