package PaymentProcess;

import java.math.BigDecimal;

public class PaymentProcessor {
    private BigDecimal totalAmount;
    private String bookingId;
    private PricingPolicy strategy;

    public PaymentProcessor(PricingPolicy strategy, BigDecimal totalAmount,String bookingId){
     this.strategy = strategy;
     this.totalAmount = totalAmount;
     this.bookingId = bookingId;
    }
    
    public BigDecimal getFinalAmount(){
        return strategy.calculateFinalPrice(totalAmount);
    }

    public boolean Pay(PaymentGateway gateway){
        try {
            gateway.Pay(getFinalAmount(),bookingId);
        } catch (Exception e) {
            System.out.println("payment failed due to "+e.getLocalizedMessage());
            return false;
        }
      return true;
    }


    
}
