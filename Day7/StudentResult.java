package Day7;
import java.util.Scanner;
public class StudentResult {
    // Method to calculate total marks
    static int calculateTotal(int marks[]) {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return total;
    }
    // Method to calculate average
    static double calculateAverage(int total) {
        return total / 5.0;
    }
    // Method to check pass or fail
    static boolean checkPass(int marks[]) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }
        return true;
    }
    // Method to calculate grade
    static String calculateGrade(double average, boolean pass) {
        if (pass == false) {
            return "F";
        }
        else if (average >= 85) {
            return "A";
        }
        else if (average >= 70) {
            return "B";
        }
        else if (average >= 55) {
            return "C";
        }
        else {
            return "D";
        }
    }
    // Method to find highest mark
    static int findHighest(int marks[]) {
        int highest = marks[0];
        for (int i = 1; i < marks.length; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
            }
        }
        return highest;
    }
    // Method to find lowest mark
    static int findLowest(int marks[]) {
        int lowest = marks[0];
        for (int i = 1; i < marks.length; i++) {

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }
        return lowest;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String subjects[] = {
            "Java",
            "Database",
            "Web Technology",
            "Computer Networks",
            "Software Testing"
        };
        int marks[] = new int[5];
        // Enter student name
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        // Enter subject marks
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter marks for " + subjects[i] + ": ");
            marks[i] = sc.nextInt();
            // Validate marks
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                i--;
            }
        }
        // Calculate results
        int total = calculateTotal(marks);
        double average = calculateAverage(total);
        boolean pass = checkPass(marks);
        String grade = calculateGrade(average, pass);
        int highest = findHighest(marks);
        int lowest = findLowest(marks);
        // Find strongest and weakest subjects
        String strongest = "";
        String weakest = "";
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] == highest) {
                strongest = subjects[i];
            }
            if (marks[i] == lowest) {
                weakest = subjects[i];
            }
        }
        // Display result
        System.out.println("\n===== STUDENT RESULT =====");
        System.out.println("Student Name: " + name);
        for (int i = 0; i < marks.length; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
        System.out.println("--------------------------");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        if (pass == true) {
            System.out.println("Status: PASS");
        }
        else {
            System.out.println("Status: FAIL");
        }
        System.out.println("Grade: " + grade);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Strongest Subject: " + strongest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Weakest Subject: " + weakest);
        System.out.println("==========================");
        sc.close();
    }
}
