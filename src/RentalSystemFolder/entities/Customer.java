package RentalSystemFolder.entities;

public class Customer {
    private String name;
    private String email;
    private String phone;
    private Address address;
    private String licenseNumber;
    
    public Customer(String name, String email, String phone, Address address, String licenseNumber) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.licenseNumber = licenseNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }






}
