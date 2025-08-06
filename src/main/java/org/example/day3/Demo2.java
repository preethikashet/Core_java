package org.example.day3;

public class Demo2 {
    public static void main(String[] args) {
        //binding ->based on the dat compiler , it will call the resp datatype methods
        //Add n=new Add();
        //n.getAdd(10.4,30);
        System.out.println(new Add().getAdd(10.5,2.2));
        //object reference not stored => goes to gc
    }
}
