package Pricing.PriceCalculation;

import java.math.BigDecimal;

public abstract class ExtraDecorator implements PriceCalculator {
    protected PriceCalculator wrappedCalculator;
    
    public ExtraDecorator(PriceCalculator calculator){
     this.wrappedCalculator = calculator;
    }

    public BigDecimal calculatePrice(){
        return wrappedCalculator.calculatePrice();
    }

}
