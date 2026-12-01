import java.util.*;
public class LinkedList1 {
    public static void main(String args[]){
        LinkedList<String> ll = new LinkedList<>();
        ll.add("Kartik");
        System.out.println(ll);
        ll.add(0,"Tanmay");
        System.out.println(ll);
        ll.addFirst("Boby");
        System.out.println(ll);
        ll.addLast("Pinki");
        System.out.println(ll);
        ll.remove();
        System.out.println(ll);
        ll.removeFirst();
        System.out.println(ll);
        ll.removeLast();
        ll.add("Sync");
        // System.out.println(ll.get());
        System.out.println(ll.getFirst());
        System.out.println(ll.getLast());
        ll.clear();
        System.out.println(ll);

        LinkedList<String> ll2 = new LinkedList<>(ll);
        System.out.println(ll2);



    }

}
