package Day6;
import java.util.ArrayList;
import java.util.List;
public class ListDemo {
    public static void main(String args[]){
        List<String> names=new ArrayList<>();
        names.add("Asha");
        names.add("Rahul");
        names.add("Meera");
        names.add("Asha");//duplicate is allowed
        System.out.println(names);
        System.out.println("First:"+names.get(0));
        System.out.println("Size:"+names.size());
        names.set(1,"Rohan");
        names.remove("Meera");
        System.out.println(names);
        System.out.println("Has Asha?"+names.contains("Asha"));
    }

    
}
