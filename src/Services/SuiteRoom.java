package Services;

public class SuiteRoom extends Room {
    public SuiteRoom(String roomNumber, RoomStatus status) {
        super(roomNumber, status);
    }

    @Override
    public RoomPricing CalculatePrice() {
        return null; // for you bro
    }

    @Override
    public BigDecimal CalculateRoomCharges(int night) {
        return null; // for you bro
    }
}