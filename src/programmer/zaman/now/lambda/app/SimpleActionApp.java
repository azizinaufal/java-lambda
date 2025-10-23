package programmer.zaman.now.lambda.app;

import programmer.zaman.now.lambda.SimpleAction;

public class SimpleActionApp {
    public static void main(String[] args) {

        //Anonymouse Class
//        SimpleAction action1 = new SimpleAction() {
//            @Override
//            public String action(String name) {
//                return "Azizi";
//            }
//        };
//        System.out.println(action1.action("Azizi"));
//
//        SimpleAction action2 = (name)->{
//          return "Hello "+ name;
//        };
//
//        System.out.println(action2.action("AZIZI"));

//        SimpleAction action1 = (String value)->{
//            return "Hello "+ value;
//        };
//        SimpleAction action2 = (value)->{
//            return "Hello "+ value;
//        };
//        System.out.println(action1.action("Budi"));
//        System.out.println(action2.action("Azizi"));
//
//        SimpleAction action3 = (String value) ->"Hello "+value;
//        SimpleAction action4 = (value) ->"Hello "+value;
        SimpleAction action5 = (value,info) -> info+value;
    }
}
