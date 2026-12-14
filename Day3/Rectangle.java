package Day3;

class Rectangle {

    int length;
    int breadth;

    void area() {
        System.out.println("Area = " + (length * breadth));
    }

    void perimeter() {
        System.out.println("Perimeter = " + (2 * (length + breadth)));
    }

    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        r1.length = 10;
        r1.breadth = 5;

        Rectangle r2 = new Rectangle();

        r2.length = 20;
        r2.breadth = 10;

        System.out.println("Rectangle 1:");
        r1.area();
        r1.perimeter();

        System.out.println("Rectangle 2:");
        r2.area();
        r2.perimeter();
    }
}