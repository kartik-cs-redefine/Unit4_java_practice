import java.util.*;
public class linkedHashSet1{
    public static void main(String args[]){
        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        lhs.add(10);
        System.out.println(lhs);
        lhs.remove(10);
        System.out.println(lhs.contains(10));
        System.out.println(lhs);

    }
}