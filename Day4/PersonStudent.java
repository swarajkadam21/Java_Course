
package Day4;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String branch;

    Student(String name, int age, int rollNumber, String branch) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    void displayDetails() {
        display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }
}

public class PersonStudent {
    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 20, 49, "IT");

        s1.displayDetails();
    }
}

