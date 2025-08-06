package org.example.day3;
//demo1 and demo1 of day3test
public class EncapsulationTest {
    private int a=10;
    int b=20;
    protected static int c=30;
    public int d=40;

    public EncapsulationTest()
    {

    }

    private void f1() {
        System.out.println("Im in f1"+a);
    }
    void f2()
    {
        System.out.println("Im in f2"+b);
    }
    protected static void f3()
    {
        System.out.println("Im in f3"+c);
    }
    public void f4()
    {
        System.out.println("Im in f4"+d);
    }

}
