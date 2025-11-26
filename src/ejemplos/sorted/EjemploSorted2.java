package ejemplos.sorted;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EjemploSorted2 {
    public static void main(String[] args) {

        List<String> nombres = Arrays.asList("Carlos", "Ana", "Pedro");

        List<String> ordenados = nombres.stream()
                .sorted((a, b) -> a.compareToIgnoreCase(b))
                .collect(Collectors.toList());

        System.out.println(ordenados);
    }
}
