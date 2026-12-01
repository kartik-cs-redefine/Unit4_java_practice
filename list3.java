import java.util.*;
public class list3 {
    public static void main(String args []){
        Vector<String> v = new Vector<>();
        v.add("Apple");
        v.add("Banana");
        v.add("Grapes");
        v.add("Pineapple");
        Enumeration<String> e = v.elements();
        while(e.hasMoreElements()){
            System.out.println(e.nextElement());
        }
    }
}
