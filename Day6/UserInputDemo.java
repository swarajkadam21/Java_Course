package Day6;
import java.util.Scanner;
public class UserInputDemo {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full name:");
        String name=sc.nextLine();
        System.out.print("Enter age:");
        int age=sc.nextInt();
        System.out.print("Enter percentage:");
        double percentage=sc.nextDouble();
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Percentage:"+percentage);
        sc.close();
    }
    
}
