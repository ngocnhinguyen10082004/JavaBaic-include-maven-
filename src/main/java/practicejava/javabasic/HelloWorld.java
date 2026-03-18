package practicejava.javabasic;

public class HelloWorld {

    public static void main(String[] args) {

        String helloWorld= "Hello World";
        System.out.println(helloWorld);
        String greeting;
        greeting="Welcome to Java998988";
        System.out.println(greeting);
        int numberA = 12;
        int numberB = 5;
        int result= numberA%numberB;
        System.out.println(result);

        int resultPlusPlus= ++numberA + numberB;
        int resultDD= numberA + --numberB;
        System.out.println(resultDD);
        System.out.println(resultPlusPlus);
        // 4. Arithmetic Operations
        //Write a Java program to print the results of the following operations.
        // Test Data:
        //a. -5 + 8 * 6
        //b. (55+9) % 9
        //c. 20 + -3*5 / 8
        //d. 5 + 15 / 3 * 2 - 8 % 3
        int numberE= -5 + 8 * 6;
        int numberF= (55+9) % 9;
        int numberG= 20 + -3*5 / 8;
        int numberH= 5 + 15 / 3 * 2 - 8 % 3;
        System.out.println("Compare E,F " + (numberE == numberF));
        System.out.println("Compare F,G " + (numberF>= numberG));
        System.out.println("Compare G,H "+ (numberG> numberH));
        System.out.println("Compare H,E " + (numberH> numberE));
    }
}