package RentalSystemFolder.Business;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import RentalSystemFolder.entities.Car;
import RentalSystemFolder.entities.Customer;

public class Reservation {

    private String reservationNumber;
    private Car car;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;

    public Reservation(String reservationNumber, Car car, Customer customer, LocalDate startDate, LocalDate endDate) {
        this.reservationNumber = reservationNumber;
        this.car = car;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = calculateTotalPrice();
    }
        
    private double calculateTotalPrice() {
        return car.getPrice() * ChronoUnit.DAYS.between(startDate, endDate);
    }

    public String getReservationNumber() {
        return reservationNumber;
    }
        
    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getTotalCost() {
        return totalCost;
    }


}
