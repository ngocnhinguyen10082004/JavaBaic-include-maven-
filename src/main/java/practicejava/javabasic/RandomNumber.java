package practicejava.javabasic;

import java.util.Random;
public class RandomNumber {
    public void randomGame() {
        Random rd = new Random();
        int luckyNumber = rd.nextInt(99) + 1;
        int randomNumber;
        int count = 0;
        System.out.println("Lucky number : " + luckyNumber);
        do {
            randomNumber = rd.nextInt(99) + 1;
            count++;
            System.out.println("Lan " + count + ": " + randomNumber);
        } while (randomNumber != luckyNumber);
        System.out.println("Trung so sau " + count + " lan quay!");

    }
}
