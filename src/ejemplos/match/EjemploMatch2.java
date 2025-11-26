package ejemplos.match;

import java.util.Arrays;

public class EjemploMatch2 {
    public static void main(String[] args) {

        boolean todosMayores = Arrays.asList(18, 20, 16, 25)
                .stream()
                .allMatch(n -> n >= 18);

        System.out.println(todosMayores);
    }
}
