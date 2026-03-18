package practicejava.homework;

import java.util.Scanner;

public class PyramidWithRepeatingNumbers {
    public static void main(String[] args) {
        Scanner my = new Scanner(System.in);
        System.out.println("Nhap so dong:");
        int n = my.nextInt();
        for (int i = 1; i <= n; i++) {
            // in khoang trang
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // in so lap lai
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
