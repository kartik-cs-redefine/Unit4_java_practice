import java.util.*;
public class sortMethod1{
    public static void main(String args[]){
        ArrayList<Float> arr = new ArrayList<>();
        int k = 5;
        while(k!=1){
            arr.add(k*10.0f);
            k--;
            arr.add(1.5f * k);
        }
        System.out.println(arr);
        Collections.sort(arr);
        System.out.println(arr);

        Iterator itr = arr.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }


    }
}