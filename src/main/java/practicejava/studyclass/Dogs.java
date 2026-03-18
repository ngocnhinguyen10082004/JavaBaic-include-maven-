package practicejava.studyclass;

//Write a Java program to create a class called "Dog" with a name and breed attribute.
// Create two instances of the "Dog" class, set their attributes using the constructor
// and modify the attributes using the setter methods and print the updated values.
public class Dogs {
    String name;
    String breed;
    public  Dogs(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }
public void  setName(String name){
        this.name=name;}
public  void  setBreed(String name){
        this.breed=breed;}
public  void  display(){
    System.out.println(("Name: " + name + ", Breed: " + breed ));
}

    public static void main(String[] args) {
        Dogs dog1 = new Dogs("Buddy",  "Brown");
        Dogs dog2 = new Dogs("Lucy",  "White");

        // Modify attributes using setters
        dog1.setName("Nhi");
        dog1.setBreed("Black");

        dog2.setName("Daisy");
        dog2.setBreed("Black");

        // Print updated values
        dog1.display();
        dog2.display();
    }
}
