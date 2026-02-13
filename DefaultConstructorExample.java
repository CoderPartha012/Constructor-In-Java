public class DefaultConstructorExample {
    String name;
    int age;

    
    void display() {  // here i write this optionally to show the default values of name and age, but it is not necessary to have this method to show the default values.
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        DefaultConstructorExample obj = new DefaultConstructorExample(); // Creating an object of the class, which will call the default constructor
        System.out.println("Name: " + obj.name); // Accessing the name variable, which will be null by default
        System.out.println("Age: " + obj.age); // Accessing the age variable, which will be 0 by default

        obj.display(); // Calling the display method to show the default values of name and age
    }
}
