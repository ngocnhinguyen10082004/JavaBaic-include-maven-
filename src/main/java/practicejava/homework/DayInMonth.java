package practicejava.homework;

import java.util.Scanner;

public class DayInMonth {
    public static void main(String[] args) {
        Scanner my = new Scanner(System.in);
        System.out.println("Nhap thang: ");
        int month = my.nextInt();

        switch (month){
            case 1:
                System.out.println(" Co 31 ngay");
                break;
            case 2:
                System.out.println("Nhap nam: ");
                int year = my.nextInt();
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    System.out.println("Co 29 ngay");
                }else{
                    System.out.println("Co 28 ngay");
                }
                break;
            case 3:
                System.out.println(" Co 31 ngay");
                break;
            case 4:
                System.out.println(" Co 30 ngay");
                break;
            case 5:
                System.out.println(" Co 31 ngay");
                break;
            case 6:
                System.out.println(" Co 30 ngay");
                break;
            case 7:
                System.out.println(" Co 31 ngay");
                break;
            case 8:
                System.out.println(" Co 31 ngay");
                break;
            case 9:
                System.out.println(" Co 30 ngay");
                break;
            case 10:
                System.out.println(" Co 31 ngay");
                break;
            case 11:
                System.out.println(" Co 30 ngay");
                break;
            case 12:
                System.out.println(" Co 31 ngay");
                break;
            default:
                System.out.println(" Thang khong hop le");
                break;
            }
        }
    }

