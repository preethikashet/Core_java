package org.example.day3;
import org.example.day1.Arithmetic;
//demo6 of day 3
public class Add1Abstract {
    //cant create object of abstract class
    Arithmetic obj5=new Arithmetic(); //"has-a" relation
    public void compute()
    {
        obj5.result=obj5.num1+obj5.num2;
    }
}
