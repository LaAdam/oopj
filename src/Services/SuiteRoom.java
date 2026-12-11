package Services;

public class SuiteRoom extends Room {
    public SuiteRoom(String roomNumber, RoomStatus status) {
        super(roomNumber, status);
    }

    @Override
    public BigDecimal CalculateRoomCharges(int night) {
        return null; // for you bro
    }
}