package Services.RoomsFactory;
import Services.Room;
import Services.RoomStatus;
public interface RoomFactory {
  Room createRoom(String roomNumber, RoomStatus status);
}