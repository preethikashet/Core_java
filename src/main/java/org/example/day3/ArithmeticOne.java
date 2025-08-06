package org.example.day3;

import org.example.day1.Read;
//demo7 AND ADDTWO
public abstract class ArithmeticOne {
    public int num1;
    public int num2;
    public int result;
    public void read() {
        System.out.println("Enter two numbers:");
        num1 = Read.sc.nextInt();
        num2 = Read.sc.nextInt();
        // result=num1+num2; (goes against the single responsibility of reading only and no computation
    }
    public abstract void compute(); //dummy function to tell its there in inherited child class

    public void display(){
        System.out.println("Num1="+num1+" Num2="+num2+" Result="+result);
    }
    public void setData(int num1,int num2){
        this.num1=num1;
        this.num2=num2;
    }
}
