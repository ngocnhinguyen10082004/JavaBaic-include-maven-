package practicejava.studyclass;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> colors = createColorsArrayList();
        for (String color : colors) {
            System.out.println(color);
        }
        System.out.println("After adding Green at index 0:");
        colors.add(0, "Green");
        for (int i = 0; i < colors.size(); i++) {
            System.out.println(colors.get(i));
        }
        // Insert
        colors.add(0, "Yellow");
        System.out.println("Add yellow:");
        for (int i = 0; i < colors.size(); i++) {
            System.out.println(colors.get(i));
        }
        // Update
        colors.set(1, "Black");
        System.out.println("Updating element at index 1:");
        System.out.println(colors);
        // Remove third element
        colors.remove(2);
        System.out.println("Removing the third element:");
        System.out.println(colors);
        // Search element
        String search = "Yellow";
        if (colors.contains(search)) {
            System.out.println("Element " + search + " found in the list.");
        } else {
            System.out.println("Element " + search + " not found.");
        }
    }
    public static ArrayList<String> createColorsArrayList() {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        return colors;
    }
}
