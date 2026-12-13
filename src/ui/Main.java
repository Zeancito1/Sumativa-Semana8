package ui;

import data.GestorServicios;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Clase principal de la Semana 6: jerarquía de servicios turísticos.
 * Llama a GestorServicios para crear los objetos de prueba y los muestra por consola.
 */
public class Main {

    public static void main(String[] args) {
        // Salida en UTF-8 para que se vean bien tildes y ñ en la consola.
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        System.out.println("==============================================");
        System.out.println("   LLANQUIHUE TOUR - Servicios turísticos");
        System.out.println("==============================================");

        GestorServicios gestor = new GestorServicios();
        gestor.crearServiciosDePrueba();
    }
}
