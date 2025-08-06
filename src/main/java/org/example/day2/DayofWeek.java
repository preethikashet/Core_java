package org.example.day2;

public enum DayofWeek {
    sunday("sun","orange"),
    monday("moon","white"),
    tuesday("mars","red"),
    wednesday("mercury","red"),
    thursday("jupiter","yellow"),
    friday("venus","white"),
    saturday("saturn","blue");

    String owner;
    String color;
    DayofWeek(String x,String y)
    {
        owner=x;
        color=y;
    }
    public void display()
    {
        System.out.println("Owner = "+owner+" Color="+color);
    }
}
