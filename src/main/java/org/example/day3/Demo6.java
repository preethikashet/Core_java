package org.example.day3;

public class Demo6 {
    public static void main(String[] args) {
        Add1Abstract obj1=new Add1Abstract();
        obj1.obj5.setData(30,40); //obj1 refers to arithmetic and obj5 of demo6
        obj1.compute(); //here no need obj5 because refers to empty compute in arithmetic
        obj1.obj5.display();
    }
}
