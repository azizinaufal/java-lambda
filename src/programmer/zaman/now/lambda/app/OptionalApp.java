package programmer.zaman.now.lambda.app;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class OptionalApp {
    public static void main(String[] args) {
        sayHello("Azizi");
        String name =null;
        sayHello(name);
    }

    public static void sayHello(String name){
        Optional.ofNullable(name).map(String::toUpperCase).ifPresentOrElse(
                value-> System.out.println("HELLO"+value),
                ()-> System.out.println("HELLO"));
        Optional<String> optionalName = Optional.ofNullable(name);
        Optional<String > optionalNameUpper = optionalName.map(value -> value.toUpperCase());
        optionalNameUpper.ifPresent(value -> System.out.println("HELLO " +value));

        String upperName=Optional.ofNullable(name).map(String::toUpperCase).orElse("TEMAN");
        System.out.println("HELLO" + upperName);
    }
}
