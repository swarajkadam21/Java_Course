package Day3;

public class Addition {
    public static void main(String args[])
    {
        int sum = 0;
        sum = addition(10,20);
        System.out.println("addition of two numbers is:"+sum);
    }
    static int addition(int a,int b){
        return a+b;
    }
    class Arithmetic{
        int multiply;
        Arithmetic(){
            System.out.println("Inside default construtor");
        }
        Arithmetic(int x,int y){
            System.out.println("Inside parameterised construtor");
        }
        int addition(int a,int b){
            return a+b;
        }
    }
    
}
