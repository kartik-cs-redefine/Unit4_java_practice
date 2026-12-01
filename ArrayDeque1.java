import java.util.*;
public class ArrayDeque1{
    public static void main(String args[]){
        ArrayDeque<String> ad = new ArrayDeque<>();
        System.out.println(ad);
        ad.add("Kar");
        ad.add("Kri");
        ad.offer("Pan");
        ad.add("Kar");
        ad.add("Kri");
        ad.offer("Pan");
        ad.add("Kartik");
        ad.add("Krish");
        ad.offer("Pankaj");
        System.out.println(ad);
        System.out.println(ad.contains("Pan"));
        ad.remove("Pan");
        ad.remove("Pan");
        System.out.println(ad.contains("Pan"));
        System.out.println(ad.poll());
        System.out.println(ad);
        System.out.println(ad.pollFirst());
        System.out.println(ad);
        System.out.println(ad.pollLast());
        System.out.println(ad);
        System.out.println(ad.offerFirst("Pinki"));
        System.out.println(ad.offerLast("Kanpur"));
        System.out.println(ad);
        ad.clear();
        System.out.println(ad);

    }
}