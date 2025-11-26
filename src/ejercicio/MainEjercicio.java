package ejercicio;

import java.util.*;
import java.util.stream.Collectors;

public class MainEjercicio {

    public static void main(String[] args) {

        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "Bogotá"),
                new Persona("Ana", 17, "Medellín"),
                new Persona("Carlos", 30, "Bogotá"),
                new Persona("Luisa", 25, "Cali"),
                new Persona("Pedro", 15, "Barranquilla")
        );

        System.out.println("--- NOMBRES DE PERSONAS ---");
        personas.stream()
                .map(Persona::getNombre)
                .forEach(System.out::println);

        System.out.println("\n--- MAYORES DE EDAD ---");
        personas.stream()
                .filter(p -> p.getEdad() >= 18)
                .forEach(System.out::println);

        System.out.println("\n--- LISTA DE NOMBRES ---");
        List<String> nombres = personas.stream()
                .map(Persona::getNombre)
                .collect(Collectors.toList());
        System.out.println(nombres);

        System.out.println("\n--- MENSAJE NOMBRE + CIUDAD ---");
        personas.stream()
                .map(p -> p.getNombre() + " vive en " + p.getCiudad())
                .forEach(System.out::println);

        System.out.println("\n--- MENSAJE PERSONALIZADO ---");
        personas.stream()
                .map(p -> "Hola " + p.getNombre() + ", tienes " + p.getEdad() + " años")
                .forEach(System.out::println);

        System.out.println("\n--- PERSONA ALEATORIA ---");
        Persona aleatoria = generarPersonaAleatoria();
        System.out.println(aleatoria);

        System.out.println("\n--- NOMBRES EN MAYÚSCULA ---");
        personas.stream()
                .map(p -> p.getNombre().toUpperCase())
                .forEach(System.out::println);

        System.out.println("\n--- PERSONAS EN BOGOTÁ ---");
        personas.stream()
                .filter(p -> p.getCiudad().equalsIgnoreCase("Bogotá"))
                .forEach(System.out::println);

        System.out.println("\n--- MENSAJES FORMATEADOS ---");
        List<String> mensajes = personas.stream()
                .map(p -> p.getNombre() + " (" + p.getEdad() + " años) es de " + p.getCiudad())
                .collect(Collectors.toList());
        mensajes.forEach(System.out::println);
    }

    public static Persona generarPersonaAleatoria() {
        Random r = new Random();
        String[] nombres = {"Juan", "Ana", "Carlos", "Luisa", "Pedro"};
        String[] ciudades = {"Bogotá", "Medellín", "Cali", "Barranquilla"};

        return new Persona(
                nombres[r.nextInt(nombres.length)],
                r.nextInt(80) + 1,
                ciudades[r.nextInt(ciudades.length)]
        );
    }
}
