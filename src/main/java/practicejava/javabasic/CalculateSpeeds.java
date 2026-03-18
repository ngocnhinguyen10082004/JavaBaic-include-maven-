package practicejava.javabasic;

public class CalculateSpeeds {
//Calculate Speeds (m/s, km/h, mph)
// Write a Java program to take the user for a distance (in meters) and the time taken
// (as three numbers: hours, minutes, seconds), and display the speed, in meters per second,
// kilometers per hour and miles per hour (hint: 1 mile = 1609 meters).
// Test Data
// Input distance in meters: 2500
// Input hour: 5
// Input minutes: 56
// Input seconds: 23
// Expected Output :
// Your speed in meters/second is 0.11691531
// Your speed in km/h is 0.42089513
// Your speed in miles/h is 0.2615880
    public static void main(String[] args) {
        double distanceMeters=2500;
        int hour=5;
        int minutes=56;
        int seconds=23;
        double convertAllSeconds= hour*60*60 + minutes*60 + seconds;
        double convertMeterToMile= distanceMeters/1609.0;
        double metersSecond= distanceMeters/convertAllSeconds;
        double kilometersHour= ((distanceMeters/1000)/(convertAllSeconds/3600));
        double milesHour=(convertMeterToMile/(convertAllSeconds/3600));
        System.out.println(convertAllSeconds);
        System.out.println("Your speed in meters/second is: " + metersSecond);
        System.out.println("Your speed in km/h is: " + kilometersHour);
        System.out.println("Your speed in miles.h is: " + milesHour);
    }
}
