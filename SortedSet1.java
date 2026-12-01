import java.util.*;
public class SortedSet1 {
    public static void main(String [] args){
        SortedSet<String> ss = new TreeSet<>();
        ss.add("Kartik");
        ss.add("Avantika");
        ss.add("Tanmay");
        ss.add("Krishna");
        ss.add("Krish");
        ss.add("Krish");
        System.out.println(ss);
        System.out.println(ss.contains("Krish"));
        ss.remove("Krish");
        System.out.println(ss);
        System.out.println(ss.size());
        System.out.println("First element : "+ss.first());
        System.out.println("Last element : "+ss.last());
    }
}
