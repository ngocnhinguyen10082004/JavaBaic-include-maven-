package practicejava.studyclass;

//public class Array {
//    static void main(String[] args) {
//        int[] numbers = {1,2,3,4,5};
//        int sum=0;
//        int soPhanTu =numbers.length;
//        for(int num : numbers){
//            sum =sum + num;
//        }
//        System.out.println("Trung binh: " + sum/soPhanTu);
//    }
//}

//import java.util.Scanner;
//public class Array {
//    public static void main(String[] args) {
//        int[] numbers = {1, 2, 3, 4, 5};
//        Scanner sr = new Scanner(System.in);
//        int soTheoMang = sr.nextInt();
//        for (int num : numbers) {
//           if(num==soTheoMang){
//               System.out.println(num);
//           }
//       }
//    }
//}


import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5};
        Scanner sr = new Scanner(System.in);
        System.out.print("Nhap so can tim: ");
        int soTheoMang = sr.nextInt();
        for(int num : numbers){
            if(num == soTheoMang){
                System.out.println("Co trong mang");
                return;
            }
        }
        System.out.println("Khong co trong mang");
    }
}
