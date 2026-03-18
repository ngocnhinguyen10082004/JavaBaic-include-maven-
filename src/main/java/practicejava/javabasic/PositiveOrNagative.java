package practicejava.javabasic;

public class PositiveOrNagative {
//    public static void main(String[] args) {
//      int numberA= 35;
//
//      if(numberA%2==0){
//          System.out.println("NumberA la so chan");
//      }else
//      {
//          System.out.println("NumberA la so le");
//      }
//    }

    public static void main(String[] args) {
        int numberA=35;
        if(numberA < 0){
            System.out.println("NumberA la so am");
        } else if (numberA> 0) {
            System.out.println(" NumberA la so duong");
        }else {
            System.out.println("NumberA =0 ");
        }
    }
}


