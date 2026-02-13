package RentalSystemFolder;

import java.time.LocalDate;
import java.util.List;

import RentalSystemFolder.Business.Reservation;
import RentalSystemFolder.Payment.PaymentImpl.CreditCardPayment;
import RentalSystemFolder.entities.Address;
import RentalSystemFolder.entities.Car;
import RentalSystemFolder.entities.Customer;

public class RentalSystemDemo {

    public static void main(String[] args) {
        System.out.println("Rental System Demo");
        RentalSystem rentalSystem = RentalSystem.getInstance(new CreditCardPayment());

        // Add cars to the rental system
        rentalSystem.addCar(new Car("Toyota", "Camry","ABC123", 2022,50,100,"Red"));
        rentalSystem.addCar(new Car("Maruti", "swift","XYZ123", 2024,45,110,"White"));
        rentalSystem.addCar(new Car("Honda", "City","MNO123", 2023,55,90,"Maroon"));
        // Create customers
        Customer customer1 = new Customer("John Doe", "john@example.com", "8197514698",new Address("Hatia", "Ranchi", "Jhankhand" ,"834003"),"DL1234");

        // Make reservations
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(3);
        List<Car> availableCars = rentalSystem.searchCar(  startDate, endDate,"Camry");
        if (!availableCars.isEmpty()) {
            Car selectedCar = availableCars.getFirst();
            Reservation reservation = rentalSystem.makeReservation(customer1, selectedCar, startDate, endDate);
            if (reservation != null) {
                boolean paymentSuccess = rentalSystem.processPayment(reservation);
                if (paymentSuccess) {
                    System.out.println("Reservation successful. Reservation ID: " + reservation.getReservationNumber());
                } else {
                    System.out.println("Payment failed. Reservation canceled.");
                    rentalSystem.cancelReservation(reservation.getReservationNumber());
                }
            } else {
                System.out.println("Selected car is not available for the given dates.");
            }
        } else {
            System.out.println("No available cars found for the given criteria.");
        }
    
    }

}
