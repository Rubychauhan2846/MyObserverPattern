package RentalSystemFolder.Payment.Interface;

public interface PaymentGateway {
    public Boolean processPayment(double amount);
}
