// Manager.java
// Subclass of Employee representing a manager

public class Manager extends Employee {
      // Additional attribute
    String department;

    // Default constructor
    public Manager() {
        super();
        this.department = "Unknown";
    }

    // Parameterized constructor
    public Manager(int id, String name, double salary, String department) {
        super(id, name, salary);
        this.department = department;
    }
    // Overridden display method
    @Override
    public void display() {
        System.out.println("in Manager display method");
        super.display();
        System.out.println("Manager Department: " + department);
    }
     // Overridden toString method
    @Override
    public String toString() {
        return super.toString() + ", Department: " + department;
    }
}
