package practicejava.javabasic;

public class ComputeBMI {
//Compute BMI
//Write a Java program to compute the body mass index (BMI).
//Test Data
//Input weight in pounds: 452
//Input height in inches: 72
//Expected Output:
//Body Mass Index is 61.30159143458721
//BMI = (weight / (height*height))
// One inch is 0.0254 meter
//  1 pound = 0.45359237 kilograms
    public static void main(String[] args) {
        int weightPounds=452;
        int heightInches=72;
        double  heightMeters = heightInches* 0.0254;
        double weightKg=weightPounds* 0.45359237;
        double BMI= weightKg/(heightMeters * heightMeters);
        System.out.println("Body Mass Index is: "+ BMI);
    }
}

