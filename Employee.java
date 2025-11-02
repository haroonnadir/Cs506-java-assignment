// Employee.java
public class Employee {
    int id;
    String name;
    double salary;

    // Default constructor
    public Employee() {
        this.id = 0;
        this.name = "Unknown";
        this.salary = 0.0;
    }

    // Parameterized constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // method to display employee details
    public void display() {
        System.out.println("in Employee display method");
        System.out.println("Employee ID: " + id + " Name: " + name + " Salary: " + salary);
    }

    // Method to return employee info as String
    public String toString() {
        return "Employee ID: " + id + ", name: " + name + ", Salary: " + salary;
    }
}
