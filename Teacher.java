// Teacher.java
// Subclass of Employee representing a teacher
public class Teacher extends Employee {
    // Additional attribute
    String qualification;

    // Default constructor
    public Teacher() {
        super();
        this.qualification = "Unknown";
    }

    // Parameterized constructor
    public Teacher(int id, String name, double salary, String qualification) {
        super(id, name, salary);
        this.qualification = qualification;
    }
// Overridden display method
    @Override
    public void display() {
        System.out.println("in Teacher display method");
        super.display();
        System.out.println("Teacher Qualification: " + qualification);
    }
// Overridden toString method
    @Override
    public String toString() {
        return super.toString() + ", Qualification: " + qualification;
    }
}
