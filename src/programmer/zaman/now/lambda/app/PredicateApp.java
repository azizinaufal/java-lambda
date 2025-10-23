package programmer.zaman.now.lambda.app;

import java.util.function.Predicate;

public class PredicateApp {
    public static void main(String[] args) {
        Predicate<String> cekBlank = value -> value.isBlank();

        System.out.println(cekBlank.test("Azizi"));
        System.out.println(cekBlank.test(""));
    }
}
