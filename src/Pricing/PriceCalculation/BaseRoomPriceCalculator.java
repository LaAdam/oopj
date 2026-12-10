package Pricing.PriceCalculation;

import java.math.BigDecimal;

public class BaseRoomPriceCalculator implements PriceCalculator{
    private Room room;
    private int nights;

    public BaseRoomPriceCalculator(Room room, int nights){
        this.room = room;
        this.nights = nights;
        
    }

    @Override
    public BigDecimal calculatePrice() {
        return room.CaclulateRoomCharges()*nights;
    }

}
