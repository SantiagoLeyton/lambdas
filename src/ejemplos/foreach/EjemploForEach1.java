package ejemplos.foreach;

import java.util.Arrays;
import java.util.List;

public class EjemploForEach1 {
    public static void main(String[] args) {

        List<String> nombres = Arrays.asList("Ana", "Luis", "Carlos");

        nombres.forEach(n -> System.out.println(n));
    }
}
