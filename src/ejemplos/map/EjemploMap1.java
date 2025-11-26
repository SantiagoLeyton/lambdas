package ejemplos.map;

import java.util.Arrays;
import java.util.List;

public class EjemploMap1 {
    public static void main(String[] args) {

        List<String> nombres = Arrays.asList("Ana", "Juan", "Pedro");

        nombres.stream()
                .map(n -> n.toUpperCase())
                .forEach(System.out::println);
    }
}
