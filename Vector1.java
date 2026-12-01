import java.util.*;
public class Vector1 {
    public static void main(String args[]){
        Vector<Integer> v = new Vector<>();
        v.addElement(10);
        System.out.println(v + " vector capacity :"+v.capacity());
        v.add(20);
        System.out.println(v + " vector capacity :"+v.capacity());
        v.add(30);
        System.out.println(v + " vector capacity :"+v.capacity());
        v.remove(1);
        System.out.println(v + "vector capacity :"+v.capacity());
        System.out.println(v.firstElement() + " vector capacity :"+v.capacity());
        System.out.println(v.lastElement() + " vector capacity :"+v.capacity());
        v.set(0,99);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        // v.add(30);
        v.add(30);
        
        System.out.println(v + " vector capacity :"+v.capacity());
        v.remove(1);
        System.out.println(v + " vector capacity :"+v.capacity());
        v.removeElementAt(0);
        System.out.println(v + " vector capacity :"+v.capacity());
        v.clear();
        System.out.println(v + " vector capacity :"+v.capacity());
    }

    
}
