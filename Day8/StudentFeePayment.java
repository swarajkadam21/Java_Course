package Day8;

import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {

    InvalidPaymentException(String message) {
        super(message);
    }
}

public class StudentFeePayment {

    static Scanner sc = new Scanner(System.in);

    // Method 1: Input validation
    static double getAmount(String message) {

        double amount = 0;

        while (true) {

            try {

                System.out.print(message);
                amount = Double.parseDouble(sc.nextLine());

                if (amount < 0) {
                    throw new InvalidPaymentException(
                        "Negative values are not allowed!"
                    );
                }

                return amount;

            }
            catch (NumberFormatException e) {

                System.out.println("Please enter a numeric value!");
            }
            catch (InvalidPaymentException e) {

                System.out.println(e.getMessage());
            }
        }
    }


    // Method 2: Payment calculation
    static double calculatePayment(double fee, double paid)
            throws InvalidPaymentException {

        if (fee <= 0) {
            throw new InvalidPaymentException(
                "Course fee must be greater than zero!"
            );
        }

        if (paid <= 0) {
            throw new InvalidPaymentException(
                "Payment must be greater than zero!"
            );
        }

        if (paid > fee) {
            throw new InvalidPaymentException(
                "Payment cannot be greater than course fee!"
            );
        }

        double balance = fee - paid;

        return balance;
    }


    // Method 3: Receipt display
    static void displayReceipt(
            int id, String name, String course,
            double fee, double paid, double balance) {

        String status;

        if (paid == 0) {
            status = "Pending";
        }
        else if (balance == 0) {
            status = "Paid";
        }
        else {
            status = "Partially Paid";
        }

        System.out.println("\n===== PAYMENT RECEIPT =====");

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Course Fee: Rs." + fee);
        System.out.println("Amount Paid: Rs." + paid);
        System.out.println("Remaining Balance: Rs." + balance);
        System.out.println("Payment Status: " + status);

        System.out.println("===========================");
    }


    // Main method
    public static void main(String[] args) {

        try {

            System.out.println("===== STUDENT FEE PAYMENT =====");

            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                throw new InvalidPaymentException(
                    "Student ID must be positive!"
                );
            }

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                throw new InvalidPaymentException(
                    "Student name cannot be blank!"
                );
            }

            System.out.print("Enter Course Name: ");
            String course = sc.nextLine().trim();

            if (course.isEmpty()) {
                throw new InvalidPaymentException(
                    "Course name cannot be blank!"
                );
            }

            double fee = getAmount("Enter Course Fee: Rs.");

            double paid = getAmount("Enter Amount Paid: Rs.");

            double balance = calculatePayment(fee, paid);

            displayReceipt(
                id, name, course, fee, paid, balance
            );

        }
        catch (NumberFormatException e) {

            System.out.println("Invalid input! Please enter numeric ID.");
        }
        catch (InvalidPaymentException e) {

            System.out.println("Payment Error: " + e.getMessage());
        }

        System.out.println("Program completed safely.");

        sc.close();
    }
}
