package programmer.zaman.now.lambda.app;

import java.util.List;
import java.util.function.Consumer;

public class ForEachApp {
    public static void main(String[] args) {
        List<String> list = List.of("Mohamad","Naufal","Azizi");

        //for loop
        for(var value:list){
            System.out.println(value);
        }

        //foreach
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println(value);
            }
        });

        //foreach Lambda
        list.forEach(value-> System.out.println(value));

        //lambda method refference
        list.forEach(System.out::println);
    }
}
