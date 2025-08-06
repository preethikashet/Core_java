package org.example.day5;

import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DemoEmployee {
    public static void main(String[] args) {
        List<EmployeeTo> emp=new ArrayList<>();
        emp.add(new EmployeeTo("Bengaluru", LocalDate.of(2008, Month.FEBRUARY,10),"Varun"));
        emp.add(new EmployeeTo("Manglore", LocalDate.of(2018, Month.JANUARY,22),"Mahesh"));
        emp.add(new EmployeeTo("Udupi", LocalDate.of(2022, Month.JULY,19),"Karthik"));
        emp.add(new EmployeeTo("Karkala", LocalDate.of(2025, Month.AUGUST,25),"kishor"));
        emp.add(new EmployeeTo("Mumbai", LocalDate.of(1999, Month.DECEMBER,29),"Bharath"));

        emp.forEach(System.out::println);
        System.out.println("\n Welcome to bengaluru city......");
        emp.stream().filter((em)->(em.getCity().equals("Bengaluru"))).forEach(System.out::println);

        System.out.println("\n Names........");
        emp.stream().map((em)->(em.getName())).forEach(System.out::println);

        System.out.println("\n month displaying here");
        emp.stream().filter((em)->(em.getDob().getMonth().equals(Month.JULY))).forEach(System.out::println);

        System.out.println("\n Belonging to Bengaluru city the number of employees........");
        Long c1=emp.stream().filter((em)->(em.getCity().equals("Bengaluru"))).count();
        System.out.println("count :"+c1);

        System.out.println("Sorted.......");
        //using comparator , when lambda function is used=> comparator is used
        //using lambda function => compareTo function is being overridden, no explicit override
        //this code provides flexibility , parameter/args can be changed as per req
        Collections.sort(emp,(x,y)->(x.getName().compareTo(y.getName())));
        emp.forEach(System.out::println);

        Object ob=new EmployeeTo();
        System.out.println("sorted in the city order");

        //here comparable is used so only one object
        //here the compareTo function has to be explicitly overridden
        //less flexibility
        Collections.sort(emp);
        emp.forEach(System.out::println);

        System.out.println("Age more than 25 years");
        emp.stream().filter((x)->(
            (Period.between(x.getDob(),LocalDate.now()).getYears()>25))).forEach(System.out::println);

    }
}
