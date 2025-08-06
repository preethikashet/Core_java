package org.example.day1;

public class Demo6 {
    public static void main(String[] args) {
        Arithmetic obj1[]=new Arithmetic[4];
        obj1[0]=new Addition();
        obj1[1]=new Subtraction();
        obj1[2]=new Multiplication();
        obj1[3]=new Division();
        System.out.println("Enter choice and 2 numbers");
        int ch=Read.sc.nextInt();
        obj1[ch-1].setData(Read.sc.nextInt(),Read.sc.nextInt());
        long startTime = System.currentTimeMillis();
        System.out.println("Process begins :"+startTime);
        obj1[ch-1].compute(); //-1 because we have option 1 2 3 4 but here as array saved in 0,1,2,3 so 1-1 to point to 0 option which is 1

        obj1[ch-1].display();
        long endTime = System.currentTimeMillis();
        System.out.println("Process Ends:"+endTime);
        System.out.println("Total duration:"+(endTime-startTime));
    }
}
