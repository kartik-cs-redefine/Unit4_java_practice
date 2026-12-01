// Write a Java program that uses a HashMap to store a Phone Book (Name as key, Phone Number as value). Implement a feature to search for a number by name.

import java.util.*;
public class ques2{
    public static void main(String args[]){
        HashMap<String,String> hm = new HashMap<>();
        hm.put("Kartik","9555900976");
        hm.put("Tanmay","6795559009");
        hm.put("Krish","69955590097");
        hm.put("Deepanshu","56955590097");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name to search");
        String search = sc.nextLine();

        if(hm.containsKey(search)){
            System.out.println(" User found ");
            System.out.println(search + ": " + hm.get(search));
        }
        else {
            System.out.println("User Not Found !!! ");

        }
        sc.close();

    }
}