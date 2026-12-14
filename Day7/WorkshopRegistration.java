package Day7;

import java.util.Scanner;

public class WorkshopRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== WORKSHOP REGISTRATION =====");

            // Participant name
            System.out.print("Enter participant name: ");
            String name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Name cannot be blank!");
                continue;
            }

            // Number of seats
            System.out.print("Enter number of seats (1-20): ");
            int seats = sc.nextInt();
            sc.nextLine();

            if (seats < 1 || seats > 20) {
                System.out.println("Invalid seats! Enter between 1 and 20.");
                continue;
            }

            // Ticket category
            System.out.println("\n1. Student - Rs.1200");
            System.out.println("2. Professional - Rs.2000");

            System.out.print("Enter category (Student/Professional): ");
            String category = sc.nextLine();

            if (!category.equalsIgnoreCase("Student") &&
                !category.equalsIgnoreCase("Professional")) {

                System.out.println("Invalid category!");
                continue;
            }

            // Early bird
            System.out.print("Early bird discount? (Y/N): ");
            String early = sc.nextLine();

            if (!early.equalsIgnoreCase("Y") &&
                !early.equalsIgnoreCase("N")) {

                System.out.println("Invalid Y/N value!");
                continue;
            }

            // Ticket price
            int price;
            String categoryName;

            if (category.equalsIgnoreCase("Student")) {
                price = 1200;
                categoryName = "Student";
            } else {
                price = 2000;
                categoryName = "Professional";
            }

            // Calculate subtotal
            double subtotal = price * seats;

            // Early bird discount
            double earlyDiscount = 0;

            if (early.equalsIgnoreCase("Y")) {
                earlyDiscount = subtotal * 10 / 100;
            }

            double amount = subtotal - earlyDiscount;

            // Group discount
            double groupDiscount = 0;

            if (seats >= 5) {
                groupDiscount = amount * 5 / 100;
            }

            // Taxable amount
            double taxableAmount = amount - groupDiscount;

            // GST calculation
            double gst = taxableAmount * 18 / 100;

            // Final amount
            double finalAmount = taxableAmount + gst;

            // Print invoice
            System.out.println("\n========== WORKSHOP INVOICE ==========");

            System.out.println("Participant Name : " + name);
            System.out.println("Ticket Category  : " + categoryName);
            System.out.println("Number of Seats  : " + seats);
            System.out.println("Price Per Seat   : Rs." + price);

            System.out.println("--------------------------------------");

            System.out.println("Subtotal         : Rs." + subtotal);
            System.out.println("Early Discount   : Rs." + earlyDiscount);
            System.out.println("Group Discount   : Rs." + groupDiscount);
            System.out.println("Taxable Amount   : Rs." + taxableAmount);
            System.out.println("GST (18%)        : Rs." + gst);

            System.out.println("--------------------------------------");

            System.out.println("FINAL AMOUNT     : Rs." + finalAmount);

            System.out.println("======================================");

            // Continue or exit
            System.out.print("\nEnter 1 to continue or 0 to exit: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) {
                System.out.println("Thank you for registering!");
                break;
            }
        }

        sc.close();
    }
}
