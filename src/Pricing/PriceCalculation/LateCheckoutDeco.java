package Pricing.PriceCalculation;

import java.math.BigDecimal;

public class LateCheckoutDeco extends ExtraDecorator{

BigDecimal price = BigDecimal.valueOf(25);

    public LateCheckoutDeco(PriceCalculator calculator) {
     super(calculator);
       
    }

    @Override
    public BigDecimal calculatePrice(){
      return super.calculatePrice().add(price);
    }

}
