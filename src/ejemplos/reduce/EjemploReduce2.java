package ejemplos.reduce;

import java.util.Arrays;

public class EjemploReduce2 {
    public static void main(String[] args) {

        int mayor = Arrays.asList(10, 3, 25, 7)
                .stream()
                .reduce(Integer::max)
                .get();

        System.out.println("Mayor: " + mayor);
    }
}
