package org.example.day4;
import java.util.function.Supplier;
public class DemoSupplier {
    public static void main(String[] args) {
        Supplier<String> supplier = () -> "Hello priyamshu, why are u here`";
        System.out.println(supplier.get());
    }
}
