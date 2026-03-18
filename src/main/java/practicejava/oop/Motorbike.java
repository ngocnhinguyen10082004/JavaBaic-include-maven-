package practicejava.oop;
public class Motorbike extends Vehicle {
    private boolean hasSidecar;
    public Motorbike(String brand, double basePrice, boolean hasSidecar) {
        super(brand, basePrice);
        this.hasSidecar = hasSidecar;
    }
    @Override
    public void displayInfo() {

        System.out.println("Has Sidecar: " + hasSidecar);
    }
    @Override
    public double calculateTax() {
        return getBasePrice() * 0.05;
    }
}

