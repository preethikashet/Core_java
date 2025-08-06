package org.example.day3;

public class Demo1 {
    public static void main(String[] args) {
        EncapsulationTest obj = new EncapsulationTest();
        // a not visible as it is private
       // System.out.println(obj.a); //compilation error
        System.out.println(obj.b);
        System.out.println(obj.c);
        System.out.println(obj.d);

        // obj.f1(); //compilation error as it is private
        obj.f2();
        obj.f3();
        obj.f4();
    }
}
