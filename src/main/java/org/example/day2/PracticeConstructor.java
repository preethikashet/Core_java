package org.example.day2;

class P1{
    public P1()
    {
        System.out.println("Im in zero Argument P1");
    }
    public P1(int x)
    {
        System.out.println("P1 one arg "+x);
    }
}
public class PracticeConstructor extends P1 { //inherited class of p1
    { //anony constructor
        System.out.println("Im in anonymous1"); //2nd execution this
    }
    public PracticeConstructor(int a) {
        super(a);
        //this(); //calling the default constructor
        System.out.println("IM in one argument constructor"); //5th this
    }
    public PracticeConstructor()
    {
        super(); //calling the super class constructor
        System.out.println("Im in zero argument constructor "); //4th this
    }
    public void f1() {
        System.out.println("Im in f1"); //last this
    }

    {
        System.out.println("in bottom anonymous"); //3rd this
    }
    static {
        System.out.println("im in static "); // first execution as higher priority
    }
}
