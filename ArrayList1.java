import java.util.*;
public class ArrayList1 {
    public static void main(String []args){
        ArrayList arr = new ArrayList();
        arr.add(10);
        System.out.println(arr);
        arr.add("kartik");
        System.out.println(arr);
        arr.add(29.2909f);
        System.out.println(arr);
        arr.remove(29.2909f);
        System.out.println(arr);
        System.out.println(arr.contains(10));
        System.out.println(arr.get(1));
        arr.add(0,"Deepanshu");
        System.out.println(arr);
        System.out.println(arr.indexOf("Deepanshu"));
        arr.set(0,"Priyanshu");
        System.out.println(arr);
        System.out.println(arr.size());
        arr.clear();
        System.out.println(arr);
        

    }
    
}
