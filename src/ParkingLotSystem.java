import java.util.*;

// Enum for Vehicle Types
enum VehicleType {
    CAR, BIKE, TRUCK;
}

// Enum for Parking Spot Types
enum ParkingSpotType {
    COMPACT, REGULAR, LARGE;
}

// Vehicle class
class Vehicle {
    private String licensePlate;
    private VehicleType type;
    
    public Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }
    
    public VehicleType getType() {
        return type;
    }
}

// ParkingSpot class
class ParkingSpot {
    private String id;
    private ParkingSpotType type;
    private boolean isOccupied;
    
    public ParkingSpot(String id, ParkingSpotType type) {
        this.id = id;
        this.type = type;
        this.isOccupied = false;
    }
    
    public boolean isAvailable() {
        return !isOccupied;
    }
    
    public void parkVehicle() {
        isOccupied = true;
    }
    
    public void removeVehicle() {
        isOccupied = false;
    }
    
    public ParkingSpotType getType() {
        return type;
    }
    
    public String getId() {
        return id;
    }
}

// Factory Pattern for ParkingSpot creation
class ParkingSpotFactory {
    public static ParkingSpot createSpot(String id, ParkingSpotType type) {
        return new ParkingSpot(id, type);
    }
}

// Singleton Pattern for ParkingLot class
class ParkingLot {
    private static ParkingLot instance;
    private Map<ParkingSpotType, List<ParkingSpot>> spots;
    
    private ParkingLot() {
        spots = new HashMap<>();
        for (ParkingSpotType type : ParkingSpotType.values()) {
            spots.put(type, new ArrayList<>());
        }
    }
    
    public static ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }
    
    public void addParkingSpot(ParkingSpot spot) {
        spots.get(spot.getType()).add(spot);
    }
    
    public boolean parkVehicle(Vehicle vehicle) {
        ParkingSpotType requiredType = getParkingSpotType(vehicle.getType());
        for (ParkingSpot spot : spots.get(requiredType)) {
            if (spot.isAvailable()) {
                spot.parkVehicle();
                System.out.println("Vehicle parked in spot: " + spot.getId());
                return true;
            }
        }
        System.out.println("No available spots for " + vehicle.getType());
        return false;
    }
    
    private ParkingSpotType getParkingSpotType(VehicleType type) {
        switch (type) {
            case BIKE: return ParkingSpotType.COMPACT;
            case CAR: return ParkingSpotType.REGULAR;
            case TRUCK: return ParkingSpotType.LARGE;
            default: throw new IllegalArgumentException("Unknown vehicle type");
        }
    }
}

// Strategy Pattern for Payment Processing
interface PaymentStrategy {
    void processPayment(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class CashPayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using Cash.");
    }
}

// New Payment Method: UPI Payment
class UpiPayment implements PaymentStrategy {
    @Override
    public void processPayment(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

// Payment Processor to dynamically select payment method
class PaymentProcessor {
    private PaymentStrategy paymentStrategy;
    
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    public void processPayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("No payment strategy selected.");
            return;
        }
        paymentStrategy.processPayment(amount);
    }
}

// Main class to demonstrate functionality
public class ParkingLotSystem {
    public static void main(String[] args) {
        ParkingLot lot = ParkingLot.getInstance();
        lot.addParkingSpot(ParkingSpotFactory.createSpot("P1", ParkingSpotType.COMPACT));
        lot.addParkingSpot(ParkingSpotFactory.createSpot("P2", ParkingSpotType.REGULAR));
        lot.addParkingSpot(ParkingSpotFactory.createSpot("P3", ParkingSpotType.LARGE));

        Vehicle bike = new Vehicle("B123", VehicleType.BIKE);
        Vehicle car = new Vehicle("C456", VehicleType.CAR);
        Vehicle truck = new Vehicle("T789", VehicleType.TRUCK);
        
        lot.parkVehicle(bike);
        lot.parkVehicle(car);
        lot.parkVehicle(truck);
        
        // Dynamic Payment Processing using Strategy Pattern
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select Payment Method: 1. Credit Card  2. Cash  3. UPI");
        int choice = scanner.nextInt();
        
        switch (choice) {
            case 1:
                paymentProcessor.setPaymentStrategy(new CreditCardPayment());
                break;
            case 2:
                paymentProcessor.setPaymentStrategy(new CashPayment());
                break;
            case 3:
                paymentProcessor.setPaymentStrategy(new UpiPayment());
                break;
            default:
                System.out.println("Invalid choice, defaulting to Cash Payment.");
                paymentProcessor.setPaymentStrategy(new CashPayment());
        }
        
        paymentProcessor.processPayment(20.0);
    }
}
