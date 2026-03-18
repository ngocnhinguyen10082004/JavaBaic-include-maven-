package practicejava.studyclass;

public class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    public static void main(String[] args) {
        Person p1 = new Person("Nhi", 21);
        Person p2 = new Person("Ngoc", 25);
        p1.display();
        p2.display();
    }

}
