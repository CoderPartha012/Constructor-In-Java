public class constructorone {
    String name;
    int age;

    constructorone() { // This is a constructor
        name = "Partha Rakshit";
        age = 24;
        System.out.println("I am from West Bengal");
    }

    void display() {
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
    }

    public static void main(String[] args) {
        constructorone obj = new constructorone(); // Creating an object of the class, which will call the constructor
        obj.display(); //  Calling the display method to show the values of name and age
        System.out.println(obj.name); //  Accessing the name variable directly
        System.out.println(obj.age); // Accessing the age variable directly
        
    }
    
}
