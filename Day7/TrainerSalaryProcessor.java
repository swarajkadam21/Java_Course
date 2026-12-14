package Day7;
import java.util.Scanner;
public class TrainerSalaryProcessor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalPayroll = 0;
        // Process 3 trainers
        for (int i = 1; i <= 3; i++) {
            System.out.println("\n===== TRAINER " + i + " DETAILS =====");
            // Trainer name
            System.out.print("Enter trainer name: ");
            String name = sc.nextLine();
            if (name.trim().isEmpty()) {
                System.out.println("Invalid name!");
                i--;
                continue;
            }
            // Base salary
            System.out.print("Enter base salary: ");
            double salary = sc.nextDouble();
            if (salary <= 0) {
                System.out.println("Salary must be greater than zero!");
                i--;
                sc.nextLine();
                continue;
            }
            // Working days
            System.out.print("Enter working days (1-31): ");
            int workingDays = sc.nextInt();
            if (workingDays < 1 || workingDays > 31) {
                System.out.println("Invalid working days!");
                i--;
                sc.nextLine();
                continue;
            }
            // Present days
            System.out.print("Enter present days: ");
            int presentDays = sc.nextInt();
            // Paid leave
            System.out.print("Enter approved paid leave days: ");
            int paidLeave = sc.nextInt();
            sc.nextLine();
            if (presentDays < 0 || paidLeave < 0 ||
                (presentDays + paidLeave) > workingDays) {

                System.out.println("Invalid attendance or leave days!");
                i--;
                continue;
            }
            // Payable days
            int payableDays = presentDays + paidLeave;
            // Daily rate
            double dailyRate = salary / workingDays;
            // Attendance percentage
            double attendance = (payableDays * 100.0) / workingDays;
            // Gross payable
            double grossPayable = dailyRate * payableDays;
            // Attendance penalty
            double penalty = 0;
            if (attendance < 75) {
                penalty = salary * 2 / 100;
            }
            // Final payable amount
            double finalPayable = grossPayable - penalty;
            if (finalPayable < 0) {
                finalPayable = 0;
            }
            // Add to total payroll
            totalPayroll = totalPayroll + finalPayable;
            // Display salary details
            System.out.println("\n===== TRAINER SALARY DETAILS =====");
            System.out.println("Trainer Name: " + name);
            System.out.println("Base Salary: Rs." + salary);
            System.out.println("Daily Rate: Rs." + dailyRate);
            System.out.println("Payable Days: " + payableDays);
            System.out.println("Attendance: " + attendance + "%");
            System.out.println("Gross Payable: Rs." + grossPayable);
            System.out.println("Attendance Penalty: Rs." + penalty);
            System.out.println("Final Payable: Rs." + finalPayable);

            System.out.println("==================================");
        }
        // Display total payroll
        System.out.println("\n===== TOTAL ACADEMY PAYROLL =====");
        System.out.println("Total Payroll: Rs." + totalPayroll);
        System.out.println("Thank you!");
        sc.close();
    }
}
