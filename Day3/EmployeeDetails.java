package Day3;

class Employee {

    int employeeId;
    String name;
    double salary;

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeDetails {

    public static void main(String[] args) {

        Employee e1 = new Employee();

        e1.employeeId = 101;
        e1.name = "Swaraj";
        e1.salary = 25000;

        Employee e2 = new Employee();

        e2.employeeId = 102;
        e2.name = "Ketan";
        e2.salary = 30000;

        e1.displayDetails();
        e2.displayDetails();
    }
}
