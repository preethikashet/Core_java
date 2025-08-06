package org.example.day2;

public class Demo1 {
    public static void main(String[] args) {
        PracticeConstructor obj1=new PracticeConstructor(10);
        obj1.f1();
        System.out.println(".............");
        PracticeConstructor obj2; // declaration
        obj2=new PracticeConstructor(10); //definiton
        //now while execution obj1 f1 will be there but for obj2 wont be there as we didnt put obj2.f1() and static also wont be there as single time execution in the entire class
    }
}
