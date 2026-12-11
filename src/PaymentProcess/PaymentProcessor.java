package PaymentProcess;

import java.math.BigDecimal;

public class PaymentProcessor {
    private PaymentGateway gateway;

    public PaymentProcessor(PaymentGateway gateway){
     this.gateway = gateway;
    }
    
    public boolean Pay(BigDecimal finalAmount,String bookingId){
        try {
          return  gateway.Pay(finalAmount,bookingId);
        } catch (Exception e) {
            System.out.println("payment failed due to "+e.getLocalizedMessage());
            return false;
        }
        

    }

    public boolean Refund(BigDecimal finalAmount,String bookingId){
            
        try {
          return  gateway.Refund(finalAmount,bookingId);
        } catch (Exception e) {
            System.out.println("refund failed due to "+e.getLocalizedMessage());
            return false;
        }
    }

    public void setGateway(PaymentGateway gateway){
        this.gateway = gateway;
    }
    public String getGateway(){
        return gateway.getName();
    }
    
}
