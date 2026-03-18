package practicejava.javabasic;

public class FindNumberMax {
//    Find Greatest Among Three Numbers
//    Write a Java program that takes three numbers from the user and prints the greatest number.
//    Test Data
//    Input the 1st number: 25
//    Input the 2nd number: 78
//    Input the 3rd number: 87
//    Expected Output :
//    The greatest: 87
    public static void main(String[] args) {
        int numberFirst = 25;
        int numberSecond = 78;
        int numberThirt = 87;
        int max;
        if (numberFirst > numberSecond) {
            max = numberFirst;
        } else {
            max = numberSecond;
        }
        if (numberThirt > max) {
            max = numberThirt;
        }
        System.out.println("The greatest: " + max);
    }
}
