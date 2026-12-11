package Pricing.PriceCalculation;

import java.math.BigDecimal;

public class PickupDeco extends ExtraDecorator{
    private BigDecimal price = BigDecimal.valueOf(20);

    public PickupDeco(PriceCalculator calculator){
        super(calculator);
    }
    @Override
    public BigDecimal calculatePrice() {
        return super.calculatePrice().add(price);
    }

}
