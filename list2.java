import java.util.List;
import java.util.ListIterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
public class list2{
    public static void main (String args[]){
        //ArrayList<Integer> l1 = new ArrayList<Integer>();
        List l1 = new ArrayList();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        l1.add(50);

        Iterator itr = l1.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next()+" ");
        }


        ArrayList<String> l2 = new ArrayList<String>();
        l2.add("Kartik");
        l2.add("Deepanshu");
        l2.add("Janvi");
        l2.add("Tanmay");
        l2.add("Krish");
        l2.add("Avantika");
        l2.add("Krishna");
        l2.add("Kshitij");

        System.out.println();
        ListIterator lr = l2.listIterator();
        int k =1 ;
        while(lr.hasNext()){
            
            System.out.print("Friend "+(k)+" :"+lr.next()+"\n");
            k=k+1;
        }
        k=k-1;
        System.out.println();
        while(lr.hasPrevious()){
            System.out.print("Friend "+(k)+" :"+lr.previous()+"\n");
            k=k-1;
        }
    }
}