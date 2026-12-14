
package Day3;

public class MethodOverloading {

    public static void main(String[] args) {

        Overloading obj = new Overloading();

        System.out.println("Addition of 2 numbers: " + obj.addition(10, 20));

        System.out.println("Addition of 3 numbers: " + obj.addition(10, 20, 30));

        System.out.println("Addition of 4 numbers: " + obj.addition(10, 20, 30, 40));

        System.out.println("Addition of 2 decimal numbers: " + obj.addition(10.5, 20.5));
    }
}

class Overloading {

    int addition(int a, int b) {
        return a + b;
    }

    int addition(int a, int b, int c) {
        return a + b + c;
    }

    int addition(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    double addition(double a, double b) {
        return a + b;
    }
}


