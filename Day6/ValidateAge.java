
package Day6;

import java.util.Scanner;

public class ValidateAge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int age = 0;

        while (true) {

            System.out.print("Enter age (1-120): ");
            String input = sc.nextLine().trim();

            try {
                age = Integer.parseInt(input);

                if (age >= 1 && age <= 120) {
                    break;
                }

                System.out.println("Age must be from 1 to 120.");

            } catch (NumberFormatException e) {

                System.out.println("Enter a whole number only.");
            }
        }

        System.out.println("Accepted age: " + age);

        sc.close();
    }
}
