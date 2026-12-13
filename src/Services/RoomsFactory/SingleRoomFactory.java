package Services.RoomsFactory;
import Services.Room;
import Services.RoomStatus;
import Services.SingleRoom;
public class SingleRoomFactory implements RoomFactory {
    @Override
    public Room createRoom(String roomNumber, RoomStatus status) {
        return new SingleRoom(roomNumber, status);
    }

}
