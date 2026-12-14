package Day6;

import java.util.Scanner;

public class ValidateStudent {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rollNo;
        float marks;

        do {
            System.out.print("Enter Roll Number: ");
            rollNo = sc.nextInt();

            System.out.print("Enter Marks: ");
            marks = sc.nextFloat();

            if (rollNo <= 0 || marks < 0 || marks > 100) {
                System.out.println("Invalid Input! Try Again.");
            }

        } while (rollNo <= 0 || marks < 0 || marks > 100);

        System.out.println("Valid Roll Number: " + rollNo);
        System.out.println("Valid Marks: " + marks);

        sc.close();
    }
}
