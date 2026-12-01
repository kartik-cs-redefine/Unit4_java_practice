import java.util.*;
public class set1{
    public static void main(String args[]){
        Set<Integer> s = new HashSet<>();
        s.add(10);
        System.out.println(s);
        s.add(20);
        System.out.println(s);
        s.add(10);
        System.out.println(s);
        s.remove(20);
        s.add(null);
        System.out.println(s);
        System.out.println(s.contains(20));

    }
}