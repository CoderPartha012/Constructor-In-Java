public class NoArgConstructor {
    String name;
    int age;

    NoArgConstructor() { // This is a no-argument constructor (default constructor)
        name = "Partha Rakshit"; // Initializing the name variable with a default value
        age = 24; // Initializing the age variable with a default value
    }

    void display() { // Method to display the values of name and age
        System.out.println("Name: " + name); // Printing the value of name
        System.out.println("Age: " + age); // Printing the value of age
    }

    public static void main(String[] args) {
        NoArgConstructor obj = new NoArgConstructor(); // Creating an object of the class, which will call the no-argument constructor
        obj.display(); // Calling the display method to show the values of name and age
    }
}
