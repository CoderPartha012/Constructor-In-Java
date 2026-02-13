public class ParameterizedConstructor {
     String name;
    int rollNo;
    double marks;

    ParameterizedConstructor(String name, int rollNo, double marks) { // Parameterized constructor with parameters name, rollNo, and marks
        this.name = name; // Assigning the value of the parameter name to the instance variable name using the this keyword to differentiate between the parameter and the instance variable
        this.rollNo = rollNo; // Assigning the value of the parameter rollNo to the instance variable rollNo using the this keyword
        this.marks = marks; // Assigning the value of the parameter marks to the instance variable marks using the this keyword
        // Mainly this keyword is used to refer to the current instance of the class and to differentiate between instance variables and parameters when they have the same name. 
        // It helps to avoid ambiguity and makes the code more readable.
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        ParameterizedConstructor obj = new ParameterizedConstructor("Partha Rakshit", 10, 85.5);
        System.out.println(obj.name); // Accessing the name variable of the obj object and printing it to the console
        System.out.println(obj.rollNo); // Accessing the rollNo variable of the obj object and printing it to the console
        System.out.println(obj.marks); // Accessing the marks variable of the obj object and printing it to the console

        obj.display(); // Calling the display method to show the values of name, rollNo, and marks
    }
}
