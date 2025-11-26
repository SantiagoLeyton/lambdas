package ejemplos.map;

import java.util.Arrays;
import java.util.List;

public class EjemploMap2 {

    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4);

        numeros.stream()
                .map(n -> n * n)
                .forEach(System.out::println);
    }
}
