package PaymentProcess;

import java.math.BigDecimal;

public class PaymentProcessor {
    private BigDecimal finalAmount;
    private String bookingId;
    private PaymentGateway gateway;

    public PaymentProcessor(BigDecimal finalAmount,String bookingId){
     this.finalAmount = finalAmount;
     this.bookingId = bookingId;
    }
    
    public boolean Pay(){
        try {
            gateway.Pay(finalAmount,bookingId);
        } catch (Exception e) {
            System.out.println("payment failed due to "+e.getLocalizedMessage());
            return false;
        }
        
      return true;
    }

    public boolean Refund(){
            
        try {
            gateway.Refund(finalAmount,bookingId);
        } catch (Exception e) {
            System.out.println("refund failed due to "+e.getLocalizedMessage());
            return false;
        }
        return true;
    }

    public void setGateway(PaymentGateway gateway){
        this.gateway = gateway;
    }
    public String getGateway(){
        return gateway.getName();
    }
    
}
