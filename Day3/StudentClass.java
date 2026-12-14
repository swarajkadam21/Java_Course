package Day3;
   class Student {

    String name;
    int rollNumber;
    String branch;
}

public class StudentClass {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Swaraj";
        s1.rollNumber = 49;
        s1.branch = "IT";

        Student s2 = new Student();

        s2.name = "Ketan";
        s2.rollNumber = 57;
        s2.branch = "IT";

        System.out.println("Student 1 Details:");
        System.out.println(s1.name);
        System.out.println(s1.rollNumber);
        System.out.println(s1.branch);

        System.out.println("Student 2 Details:");
        System.out.println(s2.name);
        System.out.println(s2.rollNumber);
        System.out.println(s2.branch);
    }
}