
package Day5;

public class MultipleCatch {
    public static void main(String args[]) {

        try {
            int[] values = {10, 20};
            System.out.println(values[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array position.");
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        catch (Exception e) {
            System.out.println("Some other problem occurred.");
        }
    }
}

