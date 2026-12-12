package oopj.src.Services;
import java.math.BigDecimal;

public class SingleRoom extends Room {
    public SingleRoom(String roomNumber, RoomStatus status) {
        super(roomNumber, status);
    }

  

    @Override
    public BigDecimal CalculateRoomCharges(int night) {
        return BigDecimal.valueOf(50*night);
    }
}