package ejemplos.filter;

import java.util.Arrays;
import java.util.List;

public class EjemploFilter1 {
    public static void main(String[] args) {
        List<Integer> edades = Arrays.asList(12, 18, 22, 30, 15);

        edades.stream()
                .filter(e -> e >= 18)
                .forEach(System.out::println);
    }
}
