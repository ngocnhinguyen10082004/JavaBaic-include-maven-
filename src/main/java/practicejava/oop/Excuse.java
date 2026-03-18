package practicejava.oop;

public class Excuse {
        public static void main(String[] args) {
            Car car = new Car("Toyota", 500000000, 5);
            Motorbike bike = new Motorbike("Honda", 50000000, false);
            System.out.println("Car");
            car.displayInfo();
            System.out.println("Tax: " + car.calculateTax());
            System.out.println();
            System.out.println("Motorbike");
            bike.displayInfo();
            System.out.println("Tax: " + bike.calculateTax());
        }
}


