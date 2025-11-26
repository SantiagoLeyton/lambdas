package ejemplos.funciones;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class EjemploPredicate {
    public static void main(String[] args) {

        Predicate<Integer> esPar = n -> n % 2 == 0;

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

        numeros.stream()
                .filter(esPar)
                .forEach(System.out::println);
    }
}
