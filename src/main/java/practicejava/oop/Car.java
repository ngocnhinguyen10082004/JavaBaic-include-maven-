package practicejava.oop;
public class Car extends Vehicle {
    private int seatingCapacity;
    public Car(String brand, double basePrice, int seatingCapacity) {
        super(brand, basePrice);
        this.seatingCapacity = seatingCapacity;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
    @Override
    public double calculateTax() {
        return getBasePrice() * 0.2;
    }
}
git init