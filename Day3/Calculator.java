package Day3;

 class Calculator {
    void  add(){
        int a=20;
        int b=10;
        System.out.println("Addition="+(a+b));
    }
    void subtract(){
        int a=20;
        int b=10;
        System.out.println("Substraction="+(a-b));
    }
    void multiply(){
        int a=20;
        int b=10;
        System.out.println("Multiplication="+(a*b));
    }
    void divide(){
        int a=20;
        int b=10;
        System.out.println("Division="+(a/b));
    }
    public static void main(String[] args) 
    {
        Calculator c=new Calculator();
        c.add();
        c.subtract();
        c.multiply();
        c.divide();
    }
}
