package Services;

import java.math.BigDecimal;

public class DoubleRoom extends Room {
    public DoubleRoom(String roomNumber, RoomStatus status) {
        super(roomNumber, status);
    }

    @Override
    public RoomPricing CalculatePrice() {
        return null; // for adam
    }

    @Override
    public BigDecimal CalculateRoomCharges(int night) {
        return null; //for adam
    }
}