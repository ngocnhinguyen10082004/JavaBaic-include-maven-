package practicejava.javabasic;

public class BasicArithmeticOperations { //Basic Arithmetic Operations
//Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of two numbers.
//Test Data:
//Input first number: 125
//Input second number: 24
//Expected Output :
//125 + 24 = 149
//125 - 24 = 101
//125 x 24 = 3000
//125 / 24 = 5
//125 mod 24 = 5
    public static void main(String[] args) {
        int numberFirst = 125;
        int numberSecond = 24;
        int sumFirstSecond = (numberFirst + numberSecond);
        int subtractFirstSecond = (numberFirst-numberSecond);
        int multiplyFirstSecond = (numberFirst * numberSecond);
        int divideFirstSecond = (numberFirst/numberSecond);
        int remaindeFirstSecond = (numberFirst%numberSecond);
        System.out.println("Summary of two numbers: "+ sumFirstSecond);
        System.out.println("Subtract of two numbers: "+ subtractFirstSecond);
        System.out.println("Multiply of two numbers: "+ multiplyFirstSecond);
        System.out.println("Divide of two numbers: " + divideFirstSecond);
        System.out.println("Remainder of two numbers: " + remaindeFirstSecond);
    }
}
