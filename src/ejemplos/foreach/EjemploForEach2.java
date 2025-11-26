package ejemplos.foreach;

import java.util.Arrays;
import java.util.List;

public class EjemploForEach2 {
    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(10, 20, 30);

        numeros.forEach(n -> System.out.println("Número: " + n));
    }
}
