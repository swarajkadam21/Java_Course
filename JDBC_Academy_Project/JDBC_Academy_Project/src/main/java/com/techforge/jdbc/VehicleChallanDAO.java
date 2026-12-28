
package com.techforge.jdbc;

import java.sql.*;
import java.util.Scanner;

public class VehicleChallanDAO {

    // Display all challans
    public void displayAllChallans() {

        String sql = "SELECT * FROM car_challan_details";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== ALL VEHICLE CHALLANS ==========");

            printHeader();

            boolean found = false;

            while (rs.next()) {
                printRow(rs);
                found = true;
            }

            if (!found) {
                System.out.println("No records found.");
            }

            printLine();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Add new challan
    public void addChallan(Scanner sc) {

        String sql = "INSERT INTO car_challan_details "
                + "(vehicle_id, brand, challan_number, "
                + "total_no_of_challans, challan_category, "
                + "amount, vehicle_owner_name, "
                + "vehicle_owner_mobile_number) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            System.out.println("\n========== ADD NEW CHALLAN ==========");

            int id = readInt(sc, "Enter Vehicle ID: ");

            System.out.print("Enter Brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter Challan Number: ");
            String challanNumber = sc.nextLine();

            int total = readInt(sc, "Enter Total Challans: ");

            System.out.print("Enter Challan Category: ");
            String category = sc.nextLine();

            double amount = readDouble(sc, "Enter Amount: ");

            System.out.print("Enter Owner Name: ");
            String owner = sc.nextLine();

            System.out.print("Enter Mobile Number: ");
            String mobile = sc.nextLine();

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.setString(2, brand);
                ps.setString(3, challanNumber);
                ps.setInt(4, total);
                ps.setString(5, category);
                ps.setDouble(6, amount);
                ps.setString(7, owner);
                ps.setString(8, mobile);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Challan added successfully!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Update existing challan
    public void updateChallan(Scanner sc) {

        String sql = "UPDATE car_challan_details SET "
                + "brand=?, challan_number=?, "
                + "total_no_of_challans=?, challan_category=?, "
                + "amount=?, vehicle_owner_name=?, "
                + "vehicle_owner_mobile_number=? "
                + "WHERE vehicle_id=?";

        try {
            System.out.println("\n========== UPDATE CHALLAN ==========");

            int id = readInt(sc, "Enter Vehicle ID to update: ");

            System.out.print("Enter New Brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter New Challan Number: ");
            String challanNumber = sc.nextLine();

            int total = readInt(sc, "Enter New Total Challans: ");

            System.out.print("Enter New Category: ");
            String category = sc.nextLine();

            double amount = readDouble(sc, "Enter New Amount: ");

            System.out.print("Enter New Owner Name: ");
            String owner = sc.nextLine();

            System.out.print("Enter New Mobile Number: ");
            String mobile = sc.nextLine();

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, brand);
                ps.setString(2, challanNumber);
                ps.setInt(3, total);
                ps.setString(4, category);
                ps.setDouble(5, amount);
                ps.setString(6, owner);
                ps.setString(7, mobile);
                ps.setInt(8, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Challan updated successfully!");
                } else {
                    System.out.println("Vehicle ID not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Delete challan
    public void deleteChallan(Scanner sc) {

        String sql = "DELETE FROM car_challan_details WHERE vehicle_id=?";

        try {
            System.out.println("\n========== DELETE CHALLAN ==========");

            int id = readInt(sc, "Enter Vehicle ID to delete: ");

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Challan deleted successfully!");
                } else {
                    System.out.println("Vehicle ID not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Search challan
    public void searchChallan(Scanner sc) {

        String sql = "SELECT * FROM car_challan_details WHERE vehicle_id=?";

        try {
            System.out.println("\n========== SEARCH CHALLAN ==========");

            int id = readInt(sc, "Enter Vehicle ID to search: ");

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        printHeader();
                        printRow(rs);
                        printLine();

                    } else {
                        System.out.println("No challan found for this Vehicle ID.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // Table heading
    private void printHeader() {

        printLine();

        System.out.printf("%-10s %-15s %-13s %-10s %-20s %-10s %-18s %-15s%n",
                "Vehicle ID",
                "Brand",
                "Challan No",
                "Total",
                "Category",
                "Amount",
                "Owner Name",
                "Mobile");

        printLine();
    }

    // Display one record
    private void printRow(ResultSet rs) throws SQLException {

        System.out.printf("%-10d %-15s %-13s %-10d %-20s %-10.2f %-18s %-15s%n",
                rs.getInt("vehicle_id"),
                rs.getString("brand"),
                rs.getString("challan_number"),
                rs.getInt("total_no_of_challans"),
                rs.getString("challan_category"),
                rs.getDouble("amount"),
                rs.getString("vehicle_owner_name"),
                rs.getString("vehicle_owner_mobile_number"));
    }

    // Table line
    private void printLine() {
        System.out.println("----------------------------------------------------------------------------------------------------------------");
    }

    // Read integer input
    private int readInt(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Read decimal input
    private double readDouble(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
