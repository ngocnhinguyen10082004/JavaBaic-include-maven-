package practicejava.studyclass;

public class Ratangle {
        double width;
        double height;
        public Ratangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        double calculateArea() {
            return width * height;
        }
        double calculatePerimeter() {
            return 2 * (width + height);
        }
    public static void main(String[] args) {
        Ratangle rect = new Ratangle(5, 3);
        System.out.println("Width: " + rect.width);
        System.out.println("Height: " + rect.height);
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Perimeter: " + rect.calculatePerimeter());
    }

}



