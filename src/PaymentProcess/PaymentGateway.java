package PaymentProcess;
import java.math.BigDecimal;


public interface PaymentGateway {
public Boolean Pay(BigDecimal amount,String bookingId);
public Boolean Refund(BigDecimal amount, String bookingId);
public String getName();
}