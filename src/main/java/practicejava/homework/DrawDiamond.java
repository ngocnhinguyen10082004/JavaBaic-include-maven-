package practicejava.homework;

import java.util.Scanner;

public class DrawDiamond {
    public static void main(String[] args) {
        Scanner my = new Scanner(System.in);
        System.out.println("Nhap so dong:");
        int n = my.nextInt();

        // nua tren
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // nua duoi
        for (int i = n - 1; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
