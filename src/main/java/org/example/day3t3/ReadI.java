package org.example.day3t3;
//arithmetictwo, addzero, demo1
public interface ReadI {
    public void read();

}
//cant have multiple public classes so without public
interface SetI {
    public void setData(int x,int y);
}

interface DisplayI {
    public void display();
}

interface ComputeI {
    public void compute();
}
interface ArithmeticI extends SetI,DisplayI,ComputeI {

}
