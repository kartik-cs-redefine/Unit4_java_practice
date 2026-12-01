// Write a Java program using ArrayList to store 5 employee objects (ID, Name, Salary). Sort the list by salary in descending order using a Comparator.
 
import java.util.*;
class Employee {
    int id;
    String name ;
    Double salary;
    Employee(int id , String name , Double salary){
        this.id=id;
        this.name = name ;
        this.salary=salary;
    }
}
public class ques3{
    public static void main(String args[]){
        ArrayList<Employee> arr = new ArrayList<>();
        arr.add(new Employee(32,"kartik",6567.34));
        arr.add(new Employee(23,"tanmay",423567.34));
        arr.add(new Employee(92,"krishna",43567.34));
        arr.add(new Employee(3,"deepanshu",90067.34));
        arr.add(new Employee(90,"krish",32567.34));


        Collections.sort(arr,(s1,s2)->Double.compare(s2.salary,s1.salary));

        for(Employee e : arr){
            System.out.println(e.id + " : " + e.name + " " + e.salary);
        }
    }
}

