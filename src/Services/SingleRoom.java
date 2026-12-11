package Services;
import java.math.BigDecimal;

public class SingleRoom extends Room {
    public SingleRoom(String roomNumber, RoomStatus status) {
        super(roomNumber, status);
    }

    @Override
    public RoomPricing CalculatePrice() {
        return null; //adam
    }

    @Override
    public BigDecimal CalculateRoomCharges(int night) {
        return null; //edit it adam
    }
}