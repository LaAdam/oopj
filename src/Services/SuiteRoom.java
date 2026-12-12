package oopj.src.Services;

import java.math.BigDecimal;

public class SuiteRoom extends Room {
    public SuiteRoom(String roomNumber, RoomStatus status) {
        super(roomNumber, status);
    }

    @Override
    public BigDecimal CalculateRoomCharges(int night) {
        return BigDecimal.valueOf((150+30)*night+25);
    }
}