package org.example.day1;

public class Demo4 {
    int x=20;
    public static void main(String[] args) {
        Addition obj1=new Addition();
        obj1.setData(10,20);
        obj1.compute();
        obj1.display();
        obj1=new Addition(); //it will create a new object
        //before that new addition line is other instance and after that new object or instance and so value of display even though 10,20 there but still will come 0

        obj1.display();

        obj1=null; //assigns object as null value

       // int x; //method scope
       // int x=0; //local scope
        //System.out.println(x);

        Demo4 obj2 =new Demo4();
        System.out.println(obj2.x);
        obj2.f1();

    }
    public void f1() {
        System.out.println("I am in F1");
    }
}
