import java.util.*;
public class TreeMap1{
    public static void main(String args []){
        TreeMap<Integer,String> tm = new TreeMap<>();
        tm.put(1,"a");
        tm.put(2,"b");
        for(Map.Entry<Integer,String> m : tm.entrySet()){
            System.out.println(m.getKey() + " : " + m.getValue());
        }
        
    }
}