package practicejava.studyclass;
import java.util.HashMap;

public class HashMapExample {
        public static void main(String[] args) {
            HashMap<Integer, String> colors = new HashMap<>();
            // Thêm dữ liệu (put)
            colors.put(1, "Red");
            colors.put(2, "Green");
            colors.put(3, "Blue");
            System.out.println("HashMap colors: " + colors);
            // Lấy dữ liệu (get)
            String color = colors.get(2);
            System.out.println("Color at key 2: " + color);
            // Kiểm tra key tồn tại
            if (colors.containsKey(3)) {
                System.out.println("Key 3 exists.");
            }
            // Duyệt toàn bộ HashMap
            System.out.println("All colors:");
            for (HashMap.Entry<Integer, String> entry : colors.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }


