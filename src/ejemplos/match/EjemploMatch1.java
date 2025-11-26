package ejemplos.match;

import java.util.Arrays;

public class EjemploMatch1 {
    public static void main(String[] args) {

        boolean hayMayor30 = Arrays.asList(10, 20, 40, 15)
                .stream()
                .anyMatch(n -> n > 30);

        System.out.println(hayMayor30);
    }
}
