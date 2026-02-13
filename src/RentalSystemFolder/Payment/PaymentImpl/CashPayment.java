package RentalSystemFolder.Payment.PaymentImpl;

import RentalSystemFolder.Payment.Interface.PaymentGateway;

public class CashPayment implements PaymentGateway {
    public Boolean processPayment(double amount) {
        System.out.println("Processing cash payment : " + amount);
        return true;
    }

}
