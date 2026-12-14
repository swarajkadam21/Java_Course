public class Array {
    public static void main(String args[])
    {
       // int Marksa[]={10,20,30,40,50};
       // System.out.println("Marks:");
       // for(int i=0;i<5;i++){
       //     System.out.println(Marksa[i]);
       int[] number={15,19,29,10,28};
       int sum=0;
       int min=number[0];
       for(int i=0;i<=4;i++){
        sum=sum+number[i];
       }
       System.out.println(sum);
       double avg=(sum/5);
       System.out.println(avg);
       

        }

    }


