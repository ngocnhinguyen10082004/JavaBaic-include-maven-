package practicejava.javabasic;

public class YearCheck {
    public static void main(String[] args) {
      int year = 2018;
        if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
            System.out.println("Nam Nhuan");
        }else{
            System.out.println("Nam khong nhuan");
        }
    }
}
