package practicejava.oop;
public class Vehicle {
    private String brand;
    private double basePrice;
    public Vehicle(String brand, double basePrice){
        this.brand = brand;
        this.basePrice = basePrice;
    }
    public String getBrand() {
        return brand;
    }
    public double getBasePrice() {
        return basePrice;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public void setBasePrice(double basePrice){
        this.basePrice = basePrice;
    }
    public void displayInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Base Price: " + basePrice);
    }
    public double calculateTax(){
        return basePrice * 0.1;
    }
}
