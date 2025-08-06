package org.example.day3t3;
//demo1, addzero, arithmetictwo,ReadI
public class Demo1 {
    public static void main(String[] args) {
        ArithmeticI obj1=new Addzero();
        obj1.setData(10,30);
        obj1.compute();
        obj1.display();
    }
}
