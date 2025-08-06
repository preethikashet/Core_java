package org.example.day3t3;
//readI, arithmetictwo, Demo1, addzero
public abstract class ArithmeticTwo implements ArithmeticI {
    int num1;
    int num2;
    int result;
    //abstract class is must as errorwil come because compute isnt there here

    @Override
    public void display() {
        System.out.println("Num1:"+num1+"Num2:"+num2+"Result:"+result);
    }

    @Override
    public void setData(int x, int y) {
    this.num1=x;
    this.num2=y;
    }

}
