package practicejava.javabasic;

public class MinutesToYearsDays {
//    Convert Minutes to Years and Days
//    Write a Java program to convert minutes into years and days.
//    Test Data
//    Input the number of minutes: 3456789
//    Expected Output :
//    3456789 minutes is approximately 6 years and 210 days
    public static void main(String[] args) {
        double numberMinutes = 3456789;
        double numberDays= numberMinutes/(24*60);
        double numberYears= numberDays/365;
        double remainDays=numberDays%365;
        System.out.println("Convert minutes into Days: "+ numberDays);
        System.out.println("Convert minutes into Years = " + numberYears +" and Days = " +remainDays);
    }
}
