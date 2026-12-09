import java.math.BigDecimal;

import PaymentProcess.*;

public class Main {
  public static void main(String[] args) {
    
    PaymentGateway g = new GPGAdapter();
    PricingPolicy p = new RamadanPolicy();
    PaymentProcessor pp = new PaymentProcessor(p,BigDecimal.valueOf(10000000),"wow");
   System.out.println(pp.Pay(g));
  }
}
