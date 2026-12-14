package Day7;
class Person {

    // Private fields
    private String name;
    private String email;
    private String phone;

    // Constructor
    Person(String name, String email, String phone) {

        if (name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Name and email cannot be blank!"
            );
        }

        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Display details
    public void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}


// Student class
class Student extends Person {

    private String studentId;
    private String enrolledCourse;

    // Constructor
    Student(String name, String email, String phone,
            String studentId, String enrolledCourse) {

        super(name, email, phone);

        this.studentId = studentId;
        this.enrolledCourse = enrolledCourse;
    }

    // Override method
    @Override
    public void displayDetails() {

        System.out.println("\n----- STUDENT DETAILS -----");

        super.displayDetails();

        System.out.println("Student ID: " + studentId);
        System.out.println("Enrolled Course: " + enrolledCourse);
    }
}


// Trainer class
class Trainer extends Person {

    private String trainerId;
    private String specialization;

    // Constructor
    Trainer(String name, String email, String phone,
            String trainerId, String specialization) {

        super(name, email, phone);

        this.trainerId = trainerId;
        this.specialization = specialization;
    }

    // Override method
    @Override
    public void displayDetails() {

        System.out.println("\n----- TRAINER DETAILS -----");

        super.displayDetails();

        System.out.println("Trainer ID: " + trainerId);
        System.out.println("Specialization: " + specialization);
    }
}


// Main class
public class AcademyManagement {

    public static void main(String[] args) {

        try {

            // Creating two students
            Student s1 = new Student(
                "Rahul",
                "rahul@gmail.com",
                "9876543210",
                "S101",
                "Java"
            );

            Student s2 = new Student(
                "Amit",
                "amit@gmail.com",
                "9876543211",
                "S102",
                "Python"
            );

            // Creating two trainers
            Trainer t1 = new Trainer(
                "Raj",
                "raj@gmail.com",
                "9876543212",
                "T101",
                "Java Development"
            );

            Trainer t2 = new Trainer(
                "Priya",
                "priya@gmail.com",
                "9876543213",
                "T102",
                "Database Management"
            );

            // Display student details
            s1.displayDetails();
            s2.displayDetails();

            // Display trainer details
            t1.displayDetails();
            t2.displayDetails();

        }
        catch (IllegalArgumentException e) {

            System.out.println("Invalid Data: " + e.getMessage());
        }
    }
}
 