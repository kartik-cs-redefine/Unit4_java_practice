import java.util.List;
import java.util.ArrayList;
public class list1{
    public static void main(String args[]){
        List l1 = new ArrayList();
        l1.add(0,10);
        l1.add(20);
        l1.add(null);
        l1.add(30);
        l1.add(1,90);
        l1.add(null);
        l1.add("Kartik");
        l1.add("Deepanshu");
        System.out.println(l1);
        System.out.println();


        List l2 = new ArrayList();
        l2.add("Avantika");
        l2.add("Krish");
        l2.addAll(l1);
        System.out.println(l2);
        System.out.println();


        System.out.println(l2.contains("Avantika"));
        System.out.println(l2.containsAll(l1));
        System.out.println(l1.isEmpty());
        System.out.println(l2.size());
        System.out.println();

        List l3 = new ArrayList();
        l3.addAll(l2);
        System.out.println(l3);
        l3.remove("Kartik");
        l3.remove("Deepanshu");
        System.out.println(l3);
        l3.removeAll(l1);
        System.out.println(l3);
        l3.clear();
        System.out.println(l3);
    }
}
