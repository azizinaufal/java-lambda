package programmer.zaman.now.lambda.app;

import java.util.function.Supplier;

public class LazzyApp {
    public static void main(String[] args) {
        testScore(()->getName(), 60);
    }

    public static void testScore(Supplier<String> name, int score){
        if(score>80){
            System.out.println("Selamat "+name.get()+ " Anda lulus");
        }else{
            System.out.println("Coba lagi tahun depan");
        }
    }

    public static String getName(){
        System.out.println("This method called");
        return "Azizi";
    }
}
