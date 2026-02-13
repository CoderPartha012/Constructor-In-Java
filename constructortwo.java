public class constructortwo {
     String name;
     int age;
    
     constructortwo(String n, int a) { // Parameterized constructor
         name = n; // Assigning the value of the parameter n to the instance variable name
         age = a; // Assigning the value of the parameter a to the instance variable age
     }
     
     public static void main(String[] args) {
         constructortwo obj1 = new constructortwo("Partha Rakshit", 24); // Creating an object of the class using the parameterized constructor, 
                 // and passing the name and age as arguments to the constructor. It will initialize the instance variables name and age with the provided values.
         System.out.println("Name: " + obj1.name); // Accessing the name variable of the obj1 object and printing it to the console
         System.out.println("Age: " + obj1.age); // Accessing the age variable of the obj1 object and printing it to the console
     }
}
