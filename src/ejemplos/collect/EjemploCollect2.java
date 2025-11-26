package ejemplos.collect;

import java.util.*;
import java.util.stream.Collectors;

public class EjemploCollect2 {
    public static void main(String[] args) {

        List<String> palabras = Arrays.asList("hola", "mundo", "java");

        List<Integer> largos = palabras.stream()
                .map(String::length)
                .collect(Collectors.toList());

        System.out.println(largos);
    }
}
