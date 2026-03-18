package practicejava.javabasic;

public class InchesToMeters {
    //Write a Java program that reads a number in inches and converts it to meters.
//Note: One inch is 0.0254 meter.
//Test Data
//Input a value for inch: 1000
//Expected Output :
//1000.0 inch is 25.4 meters
   public static void main(String[] args) {
        double INCH_TO_METER = 0.0254 ;
        int numberInch = 1000;
        double numberMeter = numberInch * INCH_TO_METER;
       System.out.println("Convert inches to meters: " + numberMeter);
   }
}
