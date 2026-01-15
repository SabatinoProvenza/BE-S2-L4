package sabatinoprovenza;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Application {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Faker faker = new Faker(Locale.ITALIAN);
        List<String> list = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            list.add(faker.dragonBall().character());
        }
        list.forEach(l -> System.out.println(l));

        System.out.println(list.size());
    }
}
