package RentalSystemFolder.Payment.PaymentImpl;

import RentalSystemFolder.Payment.Interface.PaymentGateway;

public class CreditCardPayment implements PaymentGateway {
    public Boolean processPayment(double amount) {
        System.out.println("Processing credit card payment : " + amount);

        
        return true;
    }

}
