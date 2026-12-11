package Services;
import java.math.BigDecimal;


public abstract class Room {
    private String roomNumber;
    private RoomStatus status;

    public Room(String roomNumber, RoomStatus status) {
        this.roomNumber=roomNumber;
        this.status=status;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public boolean CanBeBooked() {
        return status == RoomStatus.AVAILABLE;
    }

    public boolean CanBeCheckedIn() {
        return status == RoomStatus.AVAILABLE;
    }

    public void MarkDirty() {
        this.status = RoomStatus.DIRTY;
    }

    public void MarkCleaned() {
        this.status = RoomStatus.AVAILABLE;
    }

    public abstract RoomPricing CalculatePrice();

    public abstract BigDecimal CalculateRoomCharges(int night);

    protected void setStatus(RoomStatus status) {
        this.status = status;
    }
}