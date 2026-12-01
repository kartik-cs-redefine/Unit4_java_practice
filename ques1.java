import java.util.*;
public class ques1{
    public static void main(String args []){
        ArrayList<String> l1 = new ArrayList<>();
        l1.add("Banana");
        l1.add("Mango");
        l1.add("Grapes");
        l1.add("Pineapple");
        l1.add("WaterMelon");
        // for( String val : l1){
        //     System.out.println("Fruit : " + val);
        // }

        // foreach loop
        l1.forEach(item -> System.out.println(item));
    }
}