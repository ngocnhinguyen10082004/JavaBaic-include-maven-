package practicejava.studyclass;

public class Student {
   private int  id ;
   private String name;
   private double gpa;


public Student(int id,String name) {
    this.id=id;
    this.name=name;
}

public int getId(){
    return id;
}
public void  setId(int id){
    this.id=id;
}
    public String getName(){
        return name;
    }
    public void  setName(String name){
        this.name=name;
    }
    public double getGpa(){
        return gpa;
    }

    public void setGpa(double gpa){
        this.gpa = gpa;
    }

    public String rank() {
        if (gpa >= 8) return "Gioi";
        if (gpa >= 6.5) return "Kha";
        if (gpa >= 5) return "TB";
        return "Yeu";
    }
    public void display() {
        System.out.println("mssa: " + id);
        System.out.println("Ten: " + name);
        System.out.println("Gpa: " + gpa);
        System.out.println("Rank: " + rank());
    }

}
