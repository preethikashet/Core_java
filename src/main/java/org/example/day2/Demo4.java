package org.example.day2;

public class Demo4 {
    public static void main(String[] args) {
        int a=123;
        int b=045; //octal number so converted to decimal we get 37 , hexadecimal representation
        int c=0b111; //binary rep
        System.out.println("a;"+a);
        System.out.println("b:"+b);
        System.out.println("c:"+c);
        System.out.println(Integer.toBinaryString(a));
        Integer x=a; //converting primitive to wrapper class is called boxing
        int d=x; //converting wrapper class to primitive is called unboxing
        String s1=String.valueOf(a); //integer -> string
        System.out.println("s1:"+s1);
        Integer x1= Integer.valueOf("1111"); //string -> integer
    }
}
