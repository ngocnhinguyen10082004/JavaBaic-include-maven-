package practicejava.javabasic;

import java.util.Scanner;
public class SumSoLe {
   public static void main(String[] args) {
               Scanner sc = new Scanner(System.in);
               System.out.print("Nhap: ");
               int n = sc.nextInt();
               int sum = 0;
//               System.out.println("Cac so le la:");
//               for(int i = 1; i <= n * 2; i += 2){
//                   System.out.println(i);
//                   sum += i;
//               }
//               System.out.println("Sum of them " + sum);
                int i = 1;
                System.out.println("Cac so le la:");
                while (i <= n * 2) {
                    System.out.println(i);
                sum += i;
                i += 2;
                }
           }
       }
