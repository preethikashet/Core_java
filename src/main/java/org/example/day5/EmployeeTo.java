package org.example.day5;
import java.time.LocalDate;

import java.time.LocalDate;

public class EmployeeTo implements Comparable<EmployeeTo> {
    //this comparable is used so that @override below for compareto function works
    private String name;
    private LocalDate dob;
    private String city;

    public EmployeeTo(String city, LocalDate dob, String name) {
        this.city = city;
        this.dob = dob;
        this.name = name;
    }

    EmployeeTo()
    {

    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    @Override
    public String toString() {
        return "EmployeeTo{" +
                "name='" + name + '\'' +
                ", dob=" + dob +
                ", city='" + city + '\'' +
                '}';
    }
   /* @Override
    public int compare(Object o1,Object o2)
    {
        if(o1 instanceof EmployeeTo && o2 instanceof EmployeeTo)
        {
            return ((EmployeeTo)o1).getCity().compareTo(((EmployeeTo)o2).getCity());

        }
        return 0;
    } */

    @Override
    public int compareTo(EmployeeTo o)
    {
        if(o instanceof EmployeeTo)
        {
            return (this.getCity().compareTo(((EmployeeTo)o).getCity()));
        }
        return 0;
    }
}
