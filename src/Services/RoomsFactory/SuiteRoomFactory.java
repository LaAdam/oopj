package Services.RoomsFactory;
import Services.Room;
import Services.RoomStatus;
import Services.SuiteRoom;
public class SuiteRoomFactory implements RoomFactory {
    @Override
    public Room createRoom(String roomNumber, RoomStatus status) {
        return new SuiteRoom(roomNumber, status);
    }

}
