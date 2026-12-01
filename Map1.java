import java.util.*;
public class Map1{
    public static void main(String args []){
        // Map<Integer,String> m = new HashMap<>();
        // m.put(1,"Kartik");
        // m.put(2,"Krish");
        // System.out.println(m);
        // m.put(3,"Tanmay");
        // m.put(4,"Kshitij");
        // System.out.println(m.containsKey(3));
        // m.remove(3);
        // System.out.println(m.containsKey(3));
        // m.put(2,"Krishna");
        // System.out.println(m);


        HashMap<Integer,String> hm = new HashMap<>();
        hm.put(501,"Durga");
        hm.put(502,"Kalyani");
        hm.put(503,"Miranda");
        hm.put(504,"Tejas");
        System.out.println("Student Information :");
        System.out.println(hm);
        System.out.print("Employee's ID : ");
        System.out.println(hm.keySet());

        for(Map.Entry<Integer,String> m : hm.entrySet()){
            System.out.println(m.getKey() + " : "+ m.getValue());

        }


    }
}