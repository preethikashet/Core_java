package org.example.day4;



@FunctionalInterface
interface BiSupplier<T,U>
{
    Pair<T,U> get();
}
class Pair<T,U>
{
    T first;
    U second;
    Pair(T first,U second)
    {
        this.first=first;
        this.second=second;
    }
}

public class DemoBiSupplier {
    public static void main(String[] args) {
        BiSupplier<String,String> biSupplier=() -> new Pair<>("Hello ", "Srujan");
        Pair<String,String> result = biSupplier.get();
        System.out.println(result.first+ " "+result.second);
    }
}
