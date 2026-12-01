import java.util.*;
public class hashset1{
    public static void main(String args []){
        ArrayList<Integer> ll = new ArrayList<>();
        ll.add(61);
        ll.add(44);
        ll.add(61);
        HashSet<Integer> hs = new HashSet<>(ll);
        hs.add(10);
        hs.add(78);
        hs.add(34);
        hs.add(10);
        hs.add(45);
        hs.add(78);
        System.out.println(hs);
        System.out.println(hs.contains(10));
        hs.remove(10);
        System.out.println(hs.contains(10));
        System.out.println(hs.size());
        for (Integer k : hs){
            System.out.println(k);
        }

    }
}