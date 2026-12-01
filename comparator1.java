import java.util.*;
class Employee {
    int id ;
    String name ;
    Employee(int id , String name){
        this.id = id ;
        this.name = name ;
    }
}
public class comparator1{
    public static void main(String args[]){
        ArrayList<Employee> arr = new ArrayList<>();
        arr.add(new Employee(301,"Kartik"));
        arr.add(new Employee(602,"Tanmay"));
        arr.add(new Employee(103,"krish"));

        Collections.sort(arr , (s1,s2) -> Integer.compare(s1.id , s2.id) );
        for(Employee e : arr){
            System.out.println(e.id + " : " + e.name);
        }

    }
}