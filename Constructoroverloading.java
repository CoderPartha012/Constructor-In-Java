public class Constructoroverloading {
    String name;
    int id;
    double salary;
    String department;


    Constructoroverloading(String name, int id) { // Constructor with two parameters
        this.name = name;
        this.id = id;
    }

    Constructoroverloading(String name, int id, double salary, String department) { // Constructor with four parameters
        this.name = name; 
        this.id = id;
        this.salary = salary;
        this.department = department;
    }
    void display() { // i use this for showing the values of name, id, salary, and department for both objects, but it is not necessary to have this method to show the values.
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {
        Constructoroverloading obj1 = new Constructoroverloading("Partha", 101); // Creating an object using the constructor with two parameters
        Constructoroverloading obj2 = new Constructoroverloading("Rakshit", 102, 50000.0, "IT"); // Creating an object using the constructor with four parameters

        obj1.display(); // Calling the display method to show the values of name and id for obj1, and salary and department will show default values (0.0 and null respectively)
        obj2.display(); // Calling the display method to show the values of name, id, salary, and department for obj2

    }
}
