package ejemplos.sorted;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EjemploSorted1 {
    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(5, 1, 8, 3);

        List<Integer> ordenados = numeros.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(ordenados);
    }
}
