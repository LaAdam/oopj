package Pricing.PriceCalculation;

import java.math.BigDecimal;

public class ExtraBedDeco extends ExtraDecorator{

    private BigDecimal price = BigDecimal.valueOf(15);
    private int nights;

    public ExtraBedDeco(PriceCalculator calculator,int nights){
    super(calculator);
    this.nights = nights;
    }
    
    @Override
    public BigDecimal calculatePrice() {

        return super.calculatePrice().add(  BigDecimal.valueOf(nights).multiply(price)  );
    }

}
