package ejemplos.reduce;

import java.util.Arrays;

public class EjemploReduce1 {
    public static void main(String[] args) {

        int suma = Arrays.asList(1, 2, 3, 4)
                .stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println("Suma: " + suma);
    }
}
