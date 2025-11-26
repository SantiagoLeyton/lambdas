package ejemplos.funciones;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class EjemploFunction {
    public static void main(String[] args) {

        Function<String, Integer> contarLetras = s -> s.length();

        List<String> palabras = Arrays.asList("hola", "java", "mundo");

        palabras.stream()
                .map(contarLetras)
                .forEach(System.out::println);
    }
}
