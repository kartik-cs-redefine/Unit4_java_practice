import java.util.*;
public class PriorityQueue1 {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(12);
        pq.add(9);
        System.out.println(pq);
        pq.add(12);
        System.out.println(pq);
        pq.remove(12);
        System.out.println(pq.poll());
    }

}
