public class StringLearning {
    public static void main(String args[])
    {
        String firstName="Swaraj";
        String course= new String("Java");
        System.out.println(firstName);
        System.out.println(course);
        String a=new String("Java");
        String b=new String("Java");
        System.out.println(a==b);
        System.out.println(a.equals(b));

        //String Concatenation
        String name="Swaraj";
        int age=20;
        String message="Name:"+ name+",Age:"+age;
        System.out.println(message);
        
        //String immutability demonstration
        String text = "Java";
        text.toUpperCase();
        System.out.println(text);//java
        text=text.toUpperCase();
        System.out.println(text);//java









        
    }
    
}
