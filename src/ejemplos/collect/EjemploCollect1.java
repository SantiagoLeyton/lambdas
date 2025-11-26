package ejemplos.collect;

import java.util.*;
import java.util.stream.Collectors;

public class EjemploCollect1 {
    public static void main(String[] args) {

        List<String> nombres = Arrays.asList("Ana", "Luis", "Ana");

        Set<String> unicos = nombres.stream()
                .collect(Collectors.toSet());

        System.out.println(unicos);
    }
}
