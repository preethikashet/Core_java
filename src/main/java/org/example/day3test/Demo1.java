package org.example.day3test;

import org.example.day3.EncapsulationTest;

public class Demo1 extends EncapsulationTest{
    public static void main(String[] args) {
        EncapsulationTest obj = new EncapsulationTest(); //"has-a" relation , so not visible except public
        // a not visible as it is private
        // System.out.println(obj.a); //compilation error
        //System.out.println(obj.b); //default
        System.out.println(obj.c); //protected
        System.out.println(obj.d);

        // obj.f1(); //compilation error as it is private

        //same package ->accessible
        //obj.f2(); //default so can be accessed
        //obj.f3(); //calling through reference has-a relation
        obj.f4(); //main static, therefore f3 needs to be static to be accessed
    }
    void test1()
    {
        //f1(); //private
        //f2(); //default
        f3(); //can be accessed because of inheritance ("is-a") relation -> protected
        f4();
    }
}