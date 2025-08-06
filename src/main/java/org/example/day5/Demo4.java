package org.example.day5;
import java.util.*;
public class Demo4 {
    public static void main(String[] args) {
        Deque<Integer> dq1=new ArrayDeque<>();
        dq1.add(20);
        dq1.add(77); //add will add data to the bottom
        System.out.println(dq1);
        dq1.push(90); //push will add data to the top
        System.out.println(dq1);
        System.out.println(dq1.pop()); //remove from top
        System.out.println(dq1);
        System.out.println(dq1.remove()); //remove from top only
    }
}
