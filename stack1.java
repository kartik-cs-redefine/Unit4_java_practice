import java.util.*;
public class stack1{
    public static void main(String args[]){
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st);
        System.out.println("Popped element : "+st.pop());
        System.out.println("Popped element : "+st.pop());
        System.out.println("Popped element : "+st.pop());
        System.out.println("Is stack empty ? : "+st.isEmpty());
        int i=1;
        st.push(99);
        while(st.peek()!=50){
            st.push(i*10);
            i++;
        }
        while(!st.isEmpty()){
            System.out.println("Popped element : "+st.pop());
        }

        Stack<String> s2 = new Stack<>();
        s2.push("Kartik");
        s2.push("Krish");
        s2.push("Avantika");
        s2.push("Tanmay");
        System.out.println(s2);


    }
}