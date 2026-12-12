
import java.util.HashMap;
import java.util.Map;

import PaymentProcess.FCAdapter;
import PaymentProcess.GPGAdapter;
import PaymentProcess.PaymentProcessor;
import Pricing.Policy.GoldRPolicy;
import Pricing.Policy.PoliciesManager;
import Pricing.Policy.PricingPolicy;
import Pricing.Policy.RamadanPolicy;
import Pricing.Policy.RefundPolicy;
import Pricing.Policy.StandardPolicy;
import Pricing.Policy.StandardRPolicy;
import Services.Room;
import UI.BookingRepository;
import UI.Command;
import UI.CreateBookingCommand;

public class Main {

    public static void main(String[] args) {
        Map<String,Room> Rooms = new HashMap<>();

        BookingRepository BR = new BookingRepository();
        PricingPolicy Standard_policy = new StandardPolicy();
        PricingPolicy Ramdan_policy = new RamadanPolicy();

        RefundPolicy Standard_RPolicy = new StandardRPolicy();
        RefundPolicy GoldMember = new GoldRPolicy();

        PoliciesManager policy = new PoliciesManager();
        PoliciesManager.setPricingPolicy(Standard_policy);
        

        FCAdapter FC = new FCAdapter();
        GPGAdapter GPG = new GPGAdapter();

        PaymentProcessor PP = new PaymentProcessor(GPG);

        Command comand1 = new CreateBookingCommand(BR,policy,Rooms);

        comand1.execute();

            BR.getByID("69420").pay(PP);
            

        
    
    }


    }
