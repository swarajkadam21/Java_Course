public class evenodd {
    //Write a program to print even and odd number from 1 10 1000
    public static void main(String args[])
    {
        System.out.println("Even Numbers:");
        for (int i=1;i<=1000;i++){
            if (i%2==0){
                System.out.println(i);
            }
        }
        System.out.println("Odd Numbers:");
        for (int i=1;i<1000;i++){
            if(i%2!=0){
                System.out.println(i);
            }
        }
    }
    
}
