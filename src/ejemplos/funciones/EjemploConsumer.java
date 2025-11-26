package ejemplos.funciones;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class EjemploConsumer {
    public static void main(String[] args) {

        Consumer<String> imprimir = s -> System.out.println("Palabra: " + s);

        List<String> palabras = Arrays.asList("uno", "dos", "tres");

        palabras.forEach(imprimir);
    }
}
