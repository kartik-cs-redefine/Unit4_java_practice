import java.util.*;
public class compareTo1{
    public static void main(String args[]){
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(4);
        arr.add(63);
        arr.add(40);
        arr.add(50);
        arr.add(39);
        System.out.println(arr);
        Collections.sort(arr,(i,j)->Integer.compare(i%10,j%10));
        System.out.println(arr);


    }
}