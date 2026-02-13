package RentalSystemFolder.entities;

public class Car {

    private String licensePlate;
    private String make;
    private String model;
    private int year;
    private int price;
    private boolean isAvailable;
    private int mileage;
    private String color;

    public Car(String make, String model, String licensePlate, int year, int price,int mileage,String color) {
        this.licensePlate = licensePlate;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.isAvailable = true;
        this.mileage = mileage;
        this.color = color;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getMileage() {
        return mileage;
    }

    public String getColor() {
        return color;
    }


    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    

}
