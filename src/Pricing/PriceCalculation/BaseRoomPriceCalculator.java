package Pricing.PriceCalculation;

import java.math.BigDecimal;

import Services.Room;

public class BaseRoomPriceCalculator implements PriceCalculator{
    private Room room;
    private int nights;

    public BaseRoomPriceCalculator(Room room, int nights){
        if(nights<=0)
            throw new IllegalArgumentException("Number of nights must be at least 1.");
            
        this.room = room;
        this.nights = nights;
        
    }

    @Override
    public BigDecimal calculatePrice() {
         return room.CalculateRoomCharges(nights);
        }

}
