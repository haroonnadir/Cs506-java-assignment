// Main class to test Employee, Teacher, and Manager
public class Test {
    public static void main(String[] args) {
        System.out.println("Creating Employee, Teacher, and Manager objects...");

           // Creating objects of each class
        Employee e1 = new Employee(101, "Ali", 50000);
        e1.display();

        Teacher t1 = new Teacher(102, "Sara", 60000, "PhD");
        t1.display();

        Manager m1 = new Manager(103, "Ahmed", 70000, "IT");
        m1.display();
       
        // Demonstrating Polymorphism

        System.out.println("\nDemonstrating Polymorphism:");
        Employee e2;

        e2 = new Teacher(104, "Bilal", 65000, "MPhil");
        e2.display();       // Calls Teacher's display()    


        e2 = new Manager(105, "Hina", 80000, "HR");
        e2.display();       // Calls Manager's display()
    }
}
