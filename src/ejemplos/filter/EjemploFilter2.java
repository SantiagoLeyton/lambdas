package ejemplos.filter;

import java.util.Arrays;
import java.util.List;

public class EjemploFilter2 {
    public static void main(String[] args) {

        List<String> palabras = Arrays.asList("Agua", "Sol", "Auto", "Perro");

        palabras.stream()
                .filter(p -> p.startsWith("A"))
                .forEach(System.out::println);
    }
}
