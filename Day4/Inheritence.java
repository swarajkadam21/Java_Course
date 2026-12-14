package Day4;

 class Inheritence {
    public static void main(String args[])
    {
        Derived obj=new Derived();
        obj.fun();
        int res=obj.num2;

    }
    
}
class Base{
    int num1=30;
    int num2=20;
    void display(){
        System.out.println("inside display");
    }
    void fun(){
        System.out.println("inside fun");
    }
}
class Derived extends Base{
    int num3=30;

}  