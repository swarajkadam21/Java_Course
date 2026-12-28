package Day8;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

// Student class
class Student {

    int id;
    String name;
    String email;
    String course;

    // Constructor
    Student(int id, String name, String email, String course) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // Display student details
    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("------------------------");
    }
}


public class StudentRecordFileManager {

    static Scanner sc = new Scanner(System.in);

    static String fileName = "students.txt";


    // Method 1: Add student record
    static void addRecord() {

        try {

            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Student Email: ");
            String email = sc.nextLine().trim();

            System.out.print("Enter Course Name: ");
            String course = sc.nextLine().trim();

            // Validate input
            if (id <= 0 || name.isEmpty() ||
                email.isEmpty() || course.isEmpty()) {

                System.out.println("Invalid input! All fields are required.");
                return;
            }

            // Append record to file
            FileWriter fw = new FileWriter(fileName, true);

            fw.write(id + "," + name + "," + email + "," + course + "\n");

            fw.close();

            System.out.println("Student record added successfully!");

        }
        catch (NumberFormatException e) {

            System.out.println("Student ID must be numeric!");
        }
        catch (IOException e) {

            System.out.println("File error: " + e.getMessage());
        }
    }


    // Method 2: View all student records
    static void viewRecords() {

        File file = new File(fileName);

        if (!file.exists() || file.length() == 0) {

            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n===== ALL STUDENT RECORDS =====");

        try {

            BufferedReader br = new BufferedReader(
                new FileReader(fileName)
            );

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);

                    Student s = new Student(
                        id, data[1], data[2], data[3]
                    );

                    s.display();
                    found = true;
                }
            }

            br.close();

            if (!found) {
                System.out.println("No valid student records found.");
            }

        }
        catch (IOException e) {

            System.out.println("File reading error: " + e.getMessage());
        }
        catch (NumberFormatException e) {

            System.out.println("Invalid student ID found in file.");
        }
    }


    // Method 3: Search student by ID
    static void searchRecord() {

        try {

            System.out.print("Enter Student ID to search: ");
            int searchId = Integer.parseInt(sc.nextLine());

            File file = new File(fileName);

            if (!file.exists()) {

                System.out.println("No student records found.");
                return;
            }

            BufferedReader br = new BufferedReader(
                new FileReader(fileName)
            );

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);

                    if (id == searchId) {

                        System.out.println("\nStudent Found!");

                        Student s = new Student(
                            id, data[1], data[2], data[3]
                        );

                        s.display();

                        found = true;
                        break;
                    }
                }
            }

            br.close();

            if (!found) {

                System.out.println("Student not found!");
            }

        }
        catch (NumberFormatException e) {

            System.out.println("Please enter a valid numeric ID!");
        }
        catch (IOException e) {

            System.out.println("File reading error: " + e.getMessage());
        }
    }


    // Method 4: Display menu
    static void showMenu() {

        System.out.println("\n===== STUDENT RECORD FILE MANAGER =====");
        System.out.println("1. Add Student Record");
        System.out.println("2. View All Records");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Exit");

        System.out.print("Enter your choice: ");
    }


    // Main method
    public static void main(String[] args) {

        int choice = 0;

        // Read existing records when application starts
        viewRecords();

        while (choice != 4) {

            showMenu();

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addRecord();
                        break;

                    case 2:
                        viewRecords();
                        break;

                    case 3:
                        searchRecord();
                        break;

                    case 4:
                        System.out.println("Exiting Program...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            }
            catch (NumberFormatException e) {

                System.out.println("Please enter a valid menu number!");
            }
        }

        sc.close();
    }
}
