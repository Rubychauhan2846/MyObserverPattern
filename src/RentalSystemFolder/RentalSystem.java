package RentalSystemFolder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import RentalSystemFolder.Business.Reservation;
import RentalSystemFolder.entities.Car;
import RentalSystemFolder.entities.Customer;
import RentalSystemFolder.Payment.Interface.PaymentGateway;


public class RentalSystem {
    private static RentalSystem instance = null;
    private Map<String, Car> cars;
    private Map<String, Reservation> reservations;
    private PaymentGateway paymentProcessor;


    private RentalSystem(PaymentGateway paymentProcessor) {
        cars = new ConcurrentHashMap<>();
        reservations = new ConcurrentHashMap<>();
        this.paymentProcessor = paymentProcessor;
    }

    public static RentalSystem getInstance(PaymentGateway paymentProcessor) {
        if (instance == null) {
            instance = new RentalSystem(paymentProcessor);
        }
        return instance;
    }

    public void addCar(Car car) {
        cars.put(car.getLicensePlate(), car);
    }

    public void removeCar(String licensePlate) {
        cars.remove(licensePlate);
    }

    public List<Car> searchCar(LocalDate startDate, LocalDate endDate, String model) {
        return cars.values().stream().filter(car->car.getModel().equalsIgnoreCase(model) && car.isAvailable())
        .filter(car -> isCarAvailable(car,startDate,endDate)).collect(Collectors.toList());
    }
        
    private Boolean isCarAvailable(Car car, LocalDate startDate, LocalDate endDate) {
        reservations.values().stream().filter(reservation -> reservation.getCar().equals(car)).noneMatch(reservation -> {
            return startDate.isBefore(reservation.getEndDate()) && endDate.isAfter(reservation.getStartDate());
        });
        return true;
       
    }

     public synchronized Reservation makeReservation(Customer customer, Car car, LocalDate startDate, LocalDate endDate) {
        if (isCarAvailable(car, startDate, endDate)) {
            String reservationId = generateReservationId();
            Reservation reservation = new Reservation(reservationId, car, customer, startDate, endDate);
            reservations.put(reservationId, reservation);
            car.setAvailable(false);
            return reservation;
        }
        return null;
    }

    public synchronized void cancelReservation(String reservationId) {
        if(reservations.containsKey(reservationId)) {
            reservations.get(reservationId).getCar().setAvailable(true);
            reservations.remove(reservationId);
        }
    }

    public boolean processPayment(Reservation reservation) {
        return paymentProcessor.processPayment(reservation.getTotalCost());
    }

    private String generateReservationId() {
        return "RES" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
}
