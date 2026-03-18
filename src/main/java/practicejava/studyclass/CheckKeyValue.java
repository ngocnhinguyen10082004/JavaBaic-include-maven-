package practicejava.studyclass;

import java.util.HashMap;
import java.util.Map;
public class CheckKeyValue {
    public static void main(String[] args) {
        HashMap<Integer, String> colors = new HashMap<>();
        // Thêm dữ liệu
        colors.put(1, "Red");
        colors.put(2, "Green");
        colors.put(3, "Blue");
        System.out.println("HashMap: " + colors);
        //Test nếu map chứa key
        int keyToCheck = 2;
        if (colors.containsKey(keyToCheck)) {
            System.out.println("Value of key " + keyToCheck + " is: " + colors.get(keyToCheck));
        } else {
            System.out.println("Key not found.");
        }
        //Test nếu máp chuwasss key
        String valueToCheck = "Blue";
        if (colors.containsValue(valueToCheck)) {
            for (Map.Entry<Integer, String> entry : colors.entrySet()) {
                if (entry.getValue().equals(valueToCheck)) {
                    System.out.println("Key of value " + valueToCheck + " is: " + entry.getKey());
                }
            }
        } else {
            System.out.println("Value not found.");
        }
    }
}
