package PaymentProcess;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.thirdparty.GlobalPayGateway;

public class GPGAdapter implements PaymentGateway{
private GlobalPayGateway GPG = new GlobalPayGateway();
private String tranid;
private static Map<String, String> tranID = new HashMap<>();

@Override
public Boolean Pay(BigDecimal amount, String bookingId) {
    try {
          tranid = GPG.charge("h0t3l", amount, bookingId, bookingId);
          tranID.put(bookingId,tranid );
          return true;
    } catch (Exception e) {
     throw new RuntimeException("GPG error: "+e.getLocalizedMessage());
    }

}

@Override
public Boolean Refund(BigDecimal amount, String bookingId) {
    try {
        GPG.refund("h0t3l", tranID.get(bookingId), amount);
        return true;
    } catch (Exception e) {
        throw new RuntimeException("GPG error: "+e.getLocalizedMessage());
    }
}

@Override
public String getName() {
return "GlobalPay";
}

}
