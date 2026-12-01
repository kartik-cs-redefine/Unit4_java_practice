import java.util.*;
public class TreeSet1{
    public static void main(String args[]){
        TreeSet<Integer> t1 = new TreeSet<>();
        System.out.println(t1);
        //t1.add(null);
        System.out.println(t1);
        t1.add(99);
        t1.add(89);
        t1.add(79);
        System.out.println(t1);
        TreeSet<Integer> t2 = new TreeSet<>(t1);
        t2.add(11);
        t2.add(11);
        System.out.println(t2);
        System.out.println(t2.contains(45));
        System.out.println(t2.contains(11));
        t2.remove(11);
        System.out.println(t2);
        t2.remove(99);
        System.out.println(t2);
        System.out.println(t2.size());
        System.out.println(t1.size());
        System.out.println(t2.first());
        System.out.println(t2.last());
        System.out.println(t1.higher(80));
        System.out.println(t2.lower(89));
        System.out.println(t1.pollFirst());
        System.out.println(t1.pollLast());

    }
}