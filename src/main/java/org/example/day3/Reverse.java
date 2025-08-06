package org.example.day3;
//demo3
public class Reverse {

    public int reverse(int n)
    {
        return Integer.parseInt(reverse(String.valueOf(n))); //here the reversed string from below reverse functon and then converting to int using parseint
    }
   public String reverse(String n)
   {
       return new StringBuffer(n).reverse().toString(); //output of string buffer converted to string
   }
   public long reverse(long n)
   {
       return Long.parseLong(reverse(String.valueOf(n)));
   }
   public float reverse(float n)
   {

       //String s1=reverse(String.valueOf(n)); //first put it to string and then reverse and convert to float
       //return Float.parseFloat(s1);

       String s1=String.valueOf(n);
       String parts[]=s1.split("\\."); //split keeping . as a middle seperator
       String s2=reverse(parts[0]); //reverse each parts
       String s3=reverse(parts[1]);
       return Float.parseFloat(s2+"."+s3); //add them using .

   }
}
