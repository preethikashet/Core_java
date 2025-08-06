package org.example.day5;
//array to arraylist
import java.util.*;

public class Demo2 {
    public static void main(String[] args) {
        Integer a[]={10,20,30,40,55};
        Integer b[]=new Integer[]{25,35,45,55,65};

        List<Integer> l1= new ArrayList<>(Arrays.asList(a)); //converts array to array list
        List<Integer> l2= new ArrayList<>(Arrays.asList(b));

        System.out.println(l1);
        System.out.println(l2);

        Iterator<Integer> it=l1.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
            // System.out.println(it.next()); not req
        }

        //l1.addAll(l2);
        //l1.removeAll(l2); //removes common element between l1 and l2
        l1.retainAll(l2); //retain common elements between l1 and l2

        Integer[] c=l1.toArray(new Integer[0]);
        for(Integer x:c) {
            System.out.print(x + " ");
        }
        //System.out.println(l1);
    }
}
