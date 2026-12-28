
package com.techforge.jdbc;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VehicleChallanDAO dao = new VehicleChallanDAO();

        int choice = -1;

        do {
            System.out.println("\n==========================================");
            System.out.println("   VEHICLE CHALLAN MANAGEMENT SYSTEM");
            System.out.println("==========================================");

            System.out.println("1. Display All Challans");
            System.out.println("2. Add New Challan");
            System.out.println("3. Update Challan");
            System.out.println("4. Delete Challan");
            System.out.println("5. Search Challan");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        dao.displayAllChallans();
                        break;

                    case 2:
                        dao.addChallan(sc);
                        break;

                    case 3:
                        dao.updateChallan(sc);
                        break;

                    case 4:
                        dao.deleteChallan(sc);
                        break;

                    case 5:
                        dao.searchChallan(sc);
                        break;

                    case 0:
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }

        } while (choice != 0);

        sc.close();
    }
}
