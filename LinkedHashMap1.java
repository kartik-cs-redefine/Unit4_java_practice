import java.util.*;
public class LinkedHashMap1{
    public static void main(String [] args){
        LinkedHashMap<Integer,String> lhm = new LinkedHashMap<>();
        lhm.put(1,"A");
        lhm.put(2,"B");
        lhm.put(3,"C");

        for( Map.Entry<Integer,String> m : lhm.entrySet()){
            System.out.println(m.getKey()+ " : "+m.getValue());
        }

        System.out.println(lhm.containsKey(2));
        lhm.remove(2);
        System.out.println(lhm.containsKey(2));
        System.out.println(lhm);

    }
}