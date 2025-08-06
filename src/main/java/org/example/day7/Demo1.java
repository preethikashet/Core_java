package org.example.day7;
//throws is used for methods and not classes
public class Demo1  {
    public static void main(String[] args) throws Exception {
        System.out.println("Enter two numbers : ");
        int a=Integer.parseInt(ReadBuffer.readKeyboard());
        int b=Integer.parseInt(ReadBuffer.readKeyboard());
        int c=a+b;
        ReadBuffer.writeSCR(String.valueOf(c)); //convert from int to string
        //System.out.println(c); this is for readbuffer

        }
    }

