package PaymentProcess;
import java.math.BigDecimal;
import com.thirdparty.PayFastClient;

public class FCAdapter implements PaymentGateway{
    private PayFastClient FC = new PayFastClient();
    private int FCreply;

public static class FastPayException extends RuntimeException {
    public FastPayException(String msg) {
        super(msg);
    }
}

    @Override
    public Boolean Pay(BigDecimal amount, String bookingId) throws FastPayException {
        
       amount= amount.multiply(BigDecimal.valueOf(100));
        FCreply = FC.makeTxn(bookingId,amount.longValueExact(),"nis");
        
        switch (FCreply) {
            case 402:
                throw new FastPayException("FastPay error: Value must be larger than 0.");
            case 451:
                throw new FastPayException("FastPay error: Value is too large, must be less than 5k.");
            default:
                return true;
        
    }

    }

    @Override
    public Boolean Refund(BigDecimal amount,String bookingId) throws FastPayException{
        
       amount = amount.multiply(BigDecimal.valueOf(100));
        if(FC.reverseTxn(bookingId,amount.longValueExact()) == 0){
            return true;
        }
    throw new FastPayException("FastPay error: Value is in negative");

    }

    @Override
    public String getName() {
return "FastClient";    }

}
