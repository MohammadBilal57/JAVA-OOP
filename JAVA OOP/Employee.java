public class Employee {
    // Attributes
    private String name;
    private int id;
    private double salary;
    private static int employeeCount = 0;

    // Constructor
    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        employeeCount++;
    }

    // Encapsulation: Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        }
    }

    // Method with arguments
    public void giveRaise(double percentage) {
        salary += salary * (percentage / 100);
        System.out.println(name + " received a raise!");
    }

    // Method
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
    }

    // Static method
    public static int getEmployeeCount() {
        return employeeCount;
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating instances
        Employee emp1 = new Employee("Ali Khan", 101, 50000);
        Employee emp2 = new Employee("Sara Ahmed", 102, 60000);

        // Using methods
        emp1.displayInfo();
        emp1.giveRaise(10); // Passing argument
        System.out.println("New Salary: $" + emp1.getSalary());

        // Static method call
        System.out.println("Total Employees: " + Employee.getEmployeeCount());
    }
}